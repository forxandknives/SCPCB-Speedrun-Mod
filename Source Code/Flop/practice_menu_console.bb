Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/string_split.bb"
Include "Source Code/Flop/flopFonts.bb"
Include "Source Code/Flop/console_functions.bb"

const CONSOLE_DEFAULT  = 0
const CONSOLE_OK%      = 1
const CONSOLE_WARNING% = 2
const CONSOLE_ERROR%   = 3

const CONSOLE_MAX_LINE_AMOUNT = 25

Type FlopConsole

	field mainRect.Rectangle
	field inputRect.Rectangle
	field inputString$
	field autocompleteString$
	field cursor.Rectangle
	field cIndex% ;i already have a global called cursorIndex god dammit

	field font.FlopFont
	field lineHeight%
	field scroll%

	field err%

	field outputLineAmount%
	field commands.FlopCommand
	field consoleFunctions.ConsoleFunction
	
end type

Type FlopCommand

	field command$
	field returnMessage$
	field lineCount% ;How many lines does a command/return message take up. IGNORE FOR NOW
	field problem%
	
	field r%, g%, b%

End Type

Function CreateFlopConsole.FlopConsole(m.PracticeMenu, font.FlopFont=null)
	Local c.FlopConsole = new FlopConsole
		
	if font = null then
		AASetFont(MenuFont\font)
	else
		c\font = font
		AASetFont(c\font\font)
	endif
	
	c\err = false
	
	c\lineHeight = AAStringHeight("W")
	c\scroll = 0
	c\outputLineAmount = 0
	
	c\mainRect = New Rectangle
	c\mainRect\x = m\activeRect\x + m\padding
	c\mainRect\y = m\activeRect\y + m\padding
	c\mainRect\width = m\activeRect\width - m\padding*2
	c\mainRect\height = c\lineHeight * CONSOLE_MAX_LINE_AMOUNT
	
	c\inputRect = New Rectangle
	c\inputRect\x = c\mainRect\x
	c\inputRect\y = c\mainRect\y + c\mainRect\height + m\padding
	c\inputRect\width = c\mainRect\width
	c\inputRect\height = c\lineHeight + m\padding
	
	c\cursor = New Rectangle
	c\cursor\x = c\inputRect\x + m\padding
	c\cursor\y = c\inputRect\y + (m\padding/2)
	c\cursor\width = m\padding/4
	c\cursor\height = c\inputRect\height - m\padding
	
	c\cIndex = 0
	
	return c
end function

;Unused rightn now.
Function DoConsoleCommand(m.PracticeMenu, command$)

	Local args.Split = SplitString(command, " ")

End Function

Function FlopConsoleAlert(m.practiceMenu, error$, problem%=CONSOLE_DEFAULT)
	if m\activeScreen <> CONSOLE_SCREEN and problem = CONSOLE_ERROR then
		m\console\err = true
	endif
	AddToCommandHistory(m, error, problem)
end function

Function DeleteFlopConsole(console.FlopConsole)
	DeleteConsoleFunctions(console)
	ClearConsole(console)
	delete(console\mainRect)
	delete(console\inputRect)
	delete(console\cursor)
	delete(console)
end Function

Function ClearConsole(console.FlopConsole)

	for console\commands = each FlopCommand
		delete(console\commands)
	next
	console\outputLineAmount = 0
	console\scroll = 0
	console\err = false
end Function

Function BuildConsoleInputString(m.PracticeMenu, c.FlopConsole)

	Local char% = GetKey()
	
	if char >= 32 and char <= 126 then
	
		if c\cIndex = 0 then ;Cursor at beginning of string
			c\inputString = chr(char) + c\inputString
		else if c\cIndex = len(c\inputString) then ;Cursor at end of string
			c\inputString = c\inputString + chr(char)
		else ;Not at beginning or end of string
			Local ll$ = Left(c\inputString, c\cIndex)
			Local rr$ = Right(c\inputString, len(c\inputString) - c\cIndex)
			c\inputString = ll + chr(char) + rr
		endif
		c\cIndex = c\cIndex + 1
		
		SetAutocompleteString(c, c\inputString)
		
	endif	
		
	if KeyHit(14) Then ;Backspace
		if c\cIndex = 0 then ;Beginning of string
			;Nothing
		else if c\cIndex = len(c\inputString) then ;End of string
			c\inputString = Left(c\inputString, c\cIndex - 1)
			c\cIndex = c\cIndex - 1
		else ;Not at beginning or end of string.
			Local l$ = Left(c\inputString, c\cIndex-1)
			Local r$ = Right(c\inputString, len(c\inputString) - c\cIndex)
			c\inputString = l + r
			c\cIndex = c\cIndex - 1
		endif

		SetAutocompleteString(c, c\inputString)

	else if KeyHit(211) Then ;Delete
		if c\cIndex = len(c\inputString) Then ;End of string
			;Nothing
		else if c\cIndex = 0 Then ;Beginning of string
			c\inputString = Right(c\inputString, len(c\inputString)-1)
		else ;Not at beginning or end of string
			Local ld$ = Left(c\inputString, c\cIndex)
			Local rd$ = Right(c\inputString, len(c\inputString) - c\cIndex-1)
			c\inputString = ld + rd
		endif
		
		SetAutocompleteString(c, c\inputString)
		
	endif

	if KeyHit(203) Then ;Left arrow
		c\cIndex = c\cIndex - 1
		if c\cIndex < 0 then
			c\cIndex = 0
		endif
	else if KeyHit(205) Then ;Right arrow
		c\cIndex = c\cIndex + 1
		if c\cIndex > len(c\inputString) then
			c\cIndex = len(c\InputString)
		endif
	endif

	if KeyHit(199) Then ;Home
		c\cIndex = 0
	else if KeyHit(207) Then ;End
		c\cIndex = Len(c\inputString)
	endif

	;Auto-complete
	if KeyHit(15) Then ;Tab
		if c\autocompleteString <> "" then
			c\inputString = c\autoCompleteString + " "
			c\cIndex = len(c\inputString)
			c\autocompleteString = ""
		endif
	endif

	if KeyHit(28) Then ;Enter
		ParseConsoleCommand(m)
	endif

	Local sub$ = Mid(c\inputString, 1, c\cIndex)	
	SetToConsoleFont(c)
	Local cursorX = AAStringWidth(sub)
	Local baseCursorX% = c\inputRect\x + m\padding
	c\cursor\x = baseCursorX + cursorX

End Function

Function ParseConsoleCommand(m.PracticeMenu)

	Local command$ = m\console\inputString
	m\console\inputString = ""
	m\console\autocompleteString = ""
	m\console\cIndex = 0
	
	command = Trim(command)
	if command = "" then
		return
	endif
	;command = Lower(command)
	
	Local args.Split = SplitString(command, " ")
	if args\arr[0] <> "" then
		Local l$ = lower(args\arr[0])
		ExecuteConsoleCommand(m, Lower(l), args)
	else
		AddToCommandHistory(m, "ERROR: You somehow entered a command with an empty string!", CONSOLE_ERROR)
	endif
	
	DeleteSplitString(s.Split)
End Function

Function ExecuteConsoleCommand(m.PracticeMenu, s$, args.Split)
	for c.ConsoleFunction = each ConsoleFunction
		if c\keyword = s then
			
			;+1 because the command itself is an arg,
			;like how c++ program name is argv[0].
			if c\argAmount+1 <> args\length then
				AddToCommandHistory(m, c\keyword + ": Expected " + str(c\argAmount) + " arg(s), got " + str(args\length-1) + ".", CONSOLE_ERROR)
			else
				c\func(m, args)
			endif
			return
		endif
	next
	AddToCommandHistory(m, s + " -> is not a command.")
	return
End Function

Function AddToCommandHistory(m.PracticeMenu, command$, problem%=CONSOLE_DEFAULT)
	Local c.FlopCommand = New FlopCommand
	c\command = command
	c\problem = problem
	if m\console\font = null then
		AASetFont(MenuFont\font)
	else
		AASetFont(m\console\font\font)
	endif
	Local stringSpace% = m\activeRect\width - (m\padding*2)
	Local lineWidth% = AAStringWidth(c\command)
	Local lines% = 0
	if lineWidth > stringSpace then
		lines = Int(Ceil(Float(lineWidth) / Float(stringSpace)))
		m\console\outputLineAmount = m\console\outputLineAmount + lines
		
		;if m\console\outputLineAmount > CONSOLE_MAX_LINE_AMOUNT  And c\problem = CONSOLE_ERROR then
		;	;Set scroll to have this output at the top.
		;m\console\scroll = m\console\outputLineAmount + lines
		;endif
	else 
		lines = 1
		m\console\outputLineAmount = m\console\outputLineAmount + lines
	endif
	
	if m\console\outputLineAmount > CONSOLE_MAX_LINE_AMOUNT then
		m\console\scroll = -m\console\outputLineAmount + CONSOLE_MAX_LINE_AMOUNT
	endif
	
end function

Function SetToConsoleFont(c.FlopConsole)

	if c\font = null then
		AASetFont(Menufont\font)
	else
		AASetFont(c\font\font)
	endif

End Function

Function SetConsoleTextColor(problem%)
	select (problem)
	case CONSOLE_OK:
		Color(0, 255, 0)
	case CONSOLE_WARNING: 
		Color(255, 255, 0)
	case CONSOLE_ERROR:
		Color(255, 0, 0)
	default:
		Color(255, 255, 255)
	end select
end function

Function SetAutocompleteString(console.FlopConsole, s$)
	if s = "" then
		console\autocompleteString = ""
		return
	endif

	for c.ConsoleFunction = Each ConsoleFunction
		Local aLen% = len(s)
		if len(c\keyword) < aLen then Continue
		
		Local keywordSub$ = Mid(c\keyword, 1, aLen)
		
		if s = keywordSub then
			console\autocompleteString = c\keyword
			return
		endif
	next
	console\autocompleteString = ""
end function
