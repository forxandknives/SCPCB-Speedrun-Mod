Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/string_split.bb"

Global FlopConsoleError% = true

Type FlopCommand

	field command$
	field returnMessage$
	
	field r%, g%, b%

End Type

Function DoConsoleCommand(m.PracticeMenu, command$)

	Local args.Split = SplitString(command, " ")

End Function

Function FlopConsoleAlertError(error$)
	FlopConsoleError = true
	AddToCommandHistory(error)
end function

Function ClearConsole()
	Local commands.FlopCommand

	for commands = each FlopCommand
		delete(commands)
	next
end Function

Function AddToCommandHistory(command$)
	Local c.FlopCommand = New FlopCommand
	c\command = command
end function