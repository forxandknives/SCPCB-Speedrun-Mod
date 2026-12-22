Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/practice_menu_console.bb"
Include "Source Code/Flop/flop.bb"

Type ConsoleFunction
	field keyword$
	field func%(PracticeMenu, Split)
	field argAmount%
	field desc$
End Type

Function CreateConsoleFunction.ConsoleFunction(keyword$, func%(PracticeMenu, Split), argAmount%=0, desc$="No description")

	Local c.ConsoleFunction = New ConsoleFunction
	c\keyword = keyword
	c\func = func
	c\argAmount = argAmount
	c\desc = desc
	
End Function

Function DeleteConsoleFunctions(c.FlopConsole)
	for c\consoleFunctions = Each ConsoleFunction
		delete(c\consoleFunctions)
	next
end function

CreateConsoleFunction("hello", @console_hello, 1)
CreateConsoleFunction("clear", @console_clear, 0, "Clears the console")
CreateConsoleFunction("quit",  @console_quit, 0, "Quits the game")
CreateConsoleFunction("help",  @console_help, 0, "Lists all commands")

;;;;;;;;;;;;;;;;;;;;;;;;;;;ACTUAL CONSOLE FUNCTIONS;;;;;;;;;;;;;;;;;;;;;;;;;;;

Function console_hello(m.PracticeMenu, args.Split)
	;Local f.FunctionArg = First FunctionArg
	;Local a.FunctionArg = After f.FunctionArg
	;if a <> null then
	;	AddToCommandHistory(m, "Received arg when none were expected!", CONSOLE_ERROR)
	;	return
	;endif
	
	;Expects 1 arg. (+1 with keyword so actually 2)
	Local s$ = args\arr[1]
	
	AddToCommandHistory(m, "Hello: " + s)
end function

Function console_clear(m.PracticeMenu, args.Split)
	ClearConsole(m\console)
end Function

Function console_quit(m.PracticeMenu, args.Split)
	QuitGame()
end function

Function console_help(m.PracticeMenu, args.Split)
	for c.ConsoleFunction = each ConsoleFunction
		AddToCommandHistory(m, c\keyword + ": " + c\desc)
	next
end function









