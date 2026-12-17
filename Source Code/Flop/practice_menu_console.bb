Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/string_split.bb"
Include "Source Code/Flop/flopFonts.bb"

Type FlopConsole
	field font.FlopFont
	field lineHeight%
	field scroll%

	field err%

	field commandAmount%
	field commands.FlopCommand
end type

Type FlopCommand

	field command$
	field returnMessage$
	field lineCount% ;How many lines does a command/return message take up.
	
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
	c\commandAmount = 0
	return c
end function

;Unused rightn now.
Function DoConsoleCommand(m.PracticeMenu, command$)

	Local args.Split = SplitString(command, " ")

End Function

Function FlopConsoleAlertError(c.FlopConsole, error$)
	c\err = true
	AddToCommandHistory(c, error)
end function

Function DeleteFlopConsole(console.FlopConsole)
	ClearConsole(console)
	delete(console)
end Function

Function ClearConsole(console.FlopConsole)

	for console\commands = each FlopCommand
		delete(console\commands)
	next
	console\commandAmount = 0
end Function

Function AddToCommandHistory(console.FlopConsole, command$)
	Local c.FlopCommand = New FlopCommand
	c\command = command
	console\commandAmount = console\commandAmount + 1
end function