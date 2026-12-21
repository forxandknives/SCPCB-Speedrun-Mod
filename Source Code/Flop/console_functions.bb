Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/practice_menu_console.bb"

Type ConsoleFunction
	field keyword$
	field func%(PracticeMenu)
	field expectedArgs%
End Type

Type FunctionArg
	field arg$
End Type

Function CreateConsoleFunction.ConsoleFunction(keyword$, func%(PracticeMenu), args%=0)

	Local c.ConsoleFunction = New ConsoleFunction
	c\keyword = keyword
	c\func = func
	c\expectedArgs = args
	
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

CreateConsoleFunction("hello", @console_hello)
CreateConsoleFunction("clear", @console_clear)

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










