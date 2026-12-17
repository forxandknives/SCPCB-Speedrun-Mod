Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/string_split.bb"
Include "Source Code/Flop/flopFonts.bb"

Global FlopConsoleError% = true

Type FlopConsole
	field font.FlopFont
	field lineHeight%
	field scroll%


	field commands.FlopCommand
end type

Type FlopCommand

	field command$
	field returnMessage$
	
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
	c\lineHeight = AAStringHeight("W")
	return c
end function

Function DoConsoleCommand(m.PracticeMenu, command$)

	Local args.Split = SplitString(command, " ")

End Function

Function FlopConsoleAlertError(error$)
	FlopConsoleError = true
	AddToCommandHistory(error)
end function

Function DeleteFlopConsole(console.FlopConsole)
	ClearConsole(console)
	delete(console)
end Function

Function ClearConsole(console.FlopConsole)

	for console\commands = each FlopCommand
		delete(console\commands)
	next
end Function

Function AddToCommandHistory(command$)
	Local c.FlopCommand = New FlopCommand
	c\command = command
end function