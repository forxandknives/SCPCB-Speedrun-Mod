Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/practice_menu_console.bb"

Type ConsoleFunction
	field keyword$
	field func%(PracticeMenu)
	field expectedArgs%
	field desc$
End Type

Type FunctionArg
	field arg$
End Type

Function CreateConsoleFunction.ConsoleFunction(keyword$, func%(PracticeMenu), args%=0, desc$="No description")

	Local c.ConsoleFunction = New ConsoleFunction
	c\keyword = keyword
	c\func = func
	c\expectedArgs = args
	c\desc = desc
	
End Function

Function DeleteConsoleFunctions(c.FlopConsole)
	for c\consoleFunctions = Each ConsoleFunction
		delete(c\consoleFunctions)
	next
end function

Function DeleteAllConsoleArgs()
	for a.FunctionArg = each FunctionArg
		delete(a)
	next
end function

CreateConsoleFunction("hello", @console_hello, 0)
CreateConsoleFunction("clear", @console_clear, 0, "Clears the console")
CreateConsoleFunction("quit",  @console_quit, 0, "Quits the game")
CreateConsoleFunction("help",  @console_help, 0, "Lists all commands")

;;;;;;;;;;;;;;;;;;;;;;;;;;;ACTUAL CONSOLE FUNCTIONS;;;;;;;;;;;;;;;;;;;;;;;;;;;

Function console_hello(m.PracticeMenu)
	Local f.FunctionArg = First FunctionArg
	Local a.FunctionArg = After f.FunctionArg
	if a <> null then
		AddToCommandHistory(m, "Received arg when none were expected!", CONSOLE_ERROR)
		return
	endif
	
	AddToCommandHistory(m, "Hello: " + f\arg)
end function

Function console_clear(m.PracticeMenu)
	ClearConsole(m\console)
end Function

Function console_quit(m.PracticeMenu)
	QuitGame()
end function

Function console_help(m.PracticeMenu)
	for c.ConsoleFunction = each ConsoleFunction
		AddToCommandHistory(m, c\keyword + ": " + c\desc)
	next
end function









