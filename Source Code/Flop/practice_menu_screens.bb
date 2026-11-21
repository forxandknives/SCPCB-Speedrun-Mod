Include "Source Code/Flop/flopFunctions.bb"

const HOME_SCREEN   = 0
const SECOND_SCREEN = 1
const CHEAT_SCREEN  = 2

Function CreatePracticeMenuHomeScreen(m.PracticeMenu)

	Local startX = m\rect\x + m\padding
	Local startY% = m\rect\y + m\headerRect\height + m\padding

	Local FirstButton = ui_do_button%(m, "Teleport", startX, startY, m\buttonWidth, m\buttonHeight)
	If FirstButton Then
		TeleportPlayer("room2ccont")
	Endif

	startX = startX + m\padding + m\buttonWidth
	
	Local SecondButton = ui_do_button%(m, "Second Screen", startX, startY, m\buttonWidth, m\buttonHeight)
	if SecondButton Then
		m\activeScreen = CHEAT_SCREEN
	Endif

	startX = startX + m\padding + m\buttonWidth
	
	Local toggleButton = ui_do_button(m, "OMNI", startX, startY, m\buttonWidth, m\buttonHeight, GuaranteedOmni)
	if toggleButton then
		GuaranteedOmni = not GuaranteedOmni
	endif

	startX = m\rect\x + m\padding
	startY = startY + m\padding + m\buttonHeight
	Local TestText = ui_do_text(m, "TEST TEXT AMONGUS GAY SEX", startX, startY, false, false, 0, 255, 0)

	startX = m\rect\width - m\buttonWidth/2
	startY = m\rect\height - m\buttonHeight
	Local QuitButton = ui_do_button%(m, "QUIT", startX, startY, m\buttonWidth/2, m\buttonHeight)
	if QuitButton then
		QuitGame()
	endif 

End Function

Function CreatePracticeMenuSecondScreen(m.PracticeMenu)
	
	;If text is wider than the button.
	;Local modifiedButtonWidth% = 0		
	
	Local startX = m\rect\x + m\padding
	Local startY% = m\rect\y + m\headerRect\height + m\padding
	
	Local backButton = ui_do_button%(m, "Back", startX, startY, m\buttonWidth, m\buttonHeight)
	if backButton then
		m\activeScreen = HOME_SCREEN
	endif
End Function	
	
Function CreatePracticeMenuCheatScreen(m.PracticeMenu)
	
	Local startX% = m\rect\x + m\padding
	Local startY% = m\rect\y + m\rect\height - m\padding - m\buttonHeight
	
	Local backButton = ui_do_button%(m, "<--", startX, startY, m\buttonWidth/2, m\buttonHeight)
	if backButton Then
		m\activeScreen = HOME_SCREEN
	endif
	

End Function
	
	
	
	
	
	
	
	
	
	
	