Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/string_split.bb"
Include "Source Code/Flop/flopFonts.bb"

const CONSOLE_OK%      = 0
const CONSOLE_WARNING% = 1
const CONSOLE_ERROR%   = 2

const CONSOLE_LINE_AMOUNT = 25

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

Function FlopConsoleAlert(c.FlopConsole, error$, problem%=CONSOLE_OK)
	c\err = true
	AddToCommandHistory(c, error, problem)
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
end Function

Function AddToCommandHistory(console.FlopConsole, command$, problem%=CONSOLE_OK)
	Local c.FlopCommand = New FlopCommand
	c\command = command
	c\problem = problem
	console\outputLineAmount = console\outputLineAmount + 1
end function

Function SetConsoleTextColor(problem%)
	select (problem)
	case CONSOLE_OK:
		Color(255, 255, 255)
	case CONSOLE_WARNING: 
		Color(255, 255, 0)
	case CONSOLE_ERROR:
		Color(255, 0, 0)
	default:
		Color(255, 255, 255)
	end select
end function
