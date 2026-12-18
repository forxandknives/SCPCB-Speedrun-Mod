Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/string_split.bb"
Include "Source Code/Flop/flopFonts.bb"

const CONSOLE_DEFAULT  = 0
const CONSOLE_OK%      = 1
const CONSOLE_WARNING% = 2
const CONSOLE_ERROR%   = 3

const CONSOLE_MAX_LINE_AMOUNT = 25

Type FlopConsole
	field font.FlopFont
	field lineHeight%
	field scroll%

	field err%

	field outputLineAmount%
	field commands.FlopCommand
end type

Type FlopCommand

	field command$
	field returnMessage$
	field lineCount% ;How many lines does a command/return message take up.
	field problem%
	
	field r%, g%, b%

End Type

Function CreateFlopConsole.FlopConsole(font.FlopFont=null)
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
	return c
end function

;Unused rightn now.
Function DoConsoleCommand(m.PracticeMenu, command$)

	Local args.Split = SplitString(command, " ")

End Function

Function FlopConsoleAlert(m.practiceMenu, error$, problem%=CONSOLE_DEFAULT)
	if m\activeScreen <> CONSOLE_SCREEN then
		m\console\err = true
	endif
	AddToCommandHistory(m, error, problem)
end function

Function DeleteFlopConsole(console.FlopConsole)
	ClearConsole(console)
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
		
		if m\console\outputLineAmount > CONSOLE_MAX_LINE_AMOUNT  And c\problem = CONSOLE_ERROR then
			;Set scroll to have this output at the top.
			m\console\scroll = -m\console\outputLineAmount + lines
		endif
	else 
		lines = 1
		m\console\outputLineAmount = m\console\outputLineAmount + lines
	endif
	
end function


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
