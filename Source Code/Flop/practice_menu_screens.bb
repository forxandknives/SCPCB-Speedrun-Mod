Include "Source Code/Flop/flopFunctions.bb"

const HOME_SCREEN   = 0
const SECOND_SCREEN = 1
const CHEAT_SCREEN  = 2
const TELEPORT_SCREEN = 3

Function CreatePracticeMenuHomeScreen(m.PracticeMenu)

	;REMEMBER, WE DO NOT DRAW FROM THE (X,Y) POSITION OF THE MENU	

	Local startX = m\padding
	Local startY% = m\headerRect\height + m\padding

	;Local FirstButton = ui_do_button%(m, "Teleport", startX, startY, m\buttonWidth, m\buttonHeight)
	;If FirstButton Then
	;	TeleportPlayer("room2ccont")
	;Endif

	;startY = startY + m\padding + m\buttonHeight
	
	Local SecondButton = ui_do_button%(m, "Second Screen", startX, startY, m\buttonWidth, m\buttonHeight)
	if SecondButton Then
		m\activeScreen = CHEAT_SCREEN
	Endif

	startY = startY + m\padding + m\buttonHeight
	
	Local TeleportScreen = ui_do_button(m, "Teleport", startX, startY, m\buttonWidth, m\buttonHeight)
	if TeleportScreen then
		m\activeScreen = TELEPORT_SCREEN
	endif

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
	
	Local startX = m\activeRect\x + m\padding
	Local startY% = m\headerRect\height + m\padding
	
	Local backButton = ui_do_button%(m, "Back", startX, startY, m\buttonWidth, m\buttonHeight)
	if backButton then
		m\activeScreen = HOME_SCREEN
	endif
End Function	
	
Function CreatePracticeMenuCheatScreen(m.PracticeMenu)
	
	Local startX% = m\activeRect\x + m\padding
	Local startY% = m\activeRect\y + m\padding
	
	GodMode = ui_do_button(m, "Godmode", startX, startY, m\buttonWidth, m\buttonHeight, GodMode)
	
	startX = startX + m\buttonWidth + m\padding
	
	NoClip = ui_do_button(m, "Noclip", startX, startY, m\buttonWidth, m\buttonHeight, NoClip)
	;Local backButton = ui_do_button%(m, "<--", startX, startY, m\buttonWidth/2, m\buttonHeight)
	;if backButton Then
		;m\activeScreen = HOME_SCREEN
	;endif
	

End Function
	
Function CreatePracticeMenuTeleportScreen(m.PracticeMenu)

	;I envision a 2d layout of the map (like the 'showmap' command does), and we can click
	;on each room to teleport to it.
	DrawMapForMenu(m)

End Function

Function DrawMapForMenu(m.PracticeMenu)

	Local cellHeight% = int(floor(m\rect\width * 0.1))

	For r.Rooms = Each Rooms
		If PlayerRoom\x = r\x And PlayerRoom\z = r\z Then
			Color 0, 255, 0
		Else
			Select r\RoomTemplate\name$
				
				; Entrance Zone									
				Case "room2ccont"
					Color 100, 100, 100
				Case "room860"
					Color 255, 0, 0
				Case "gateaentrance"
					Color 0, 0, 255
				Case "exit1"
					Color 0, 255, 255
				Case "room2cafeteria" 
					Color 255, 0, 255
	
				;Heavy Containment
				Case "room079"
					Color 255, 0, 0
				Case "008" 
					Color 255, 255, 0
				Case "room035"
					Color 255, 0, 255
				Case "room106"
					Color 0, 255, 255
				Case "coffin"
					Color 0, 0, 255
				Case "room049"
					Color 100, 100, 100
				Case "room2tunnel"
					Color 10, 100, 10			
				Case "room2servers"
					Color 30, 10, 10	
				
				; Light Containment	
				Case "914"
					Color 0, 0, 255
				Case "roompj"
					Color 255, 255, 0
				Case "room2closets" 
					Color 255, 0, 0
				Case "room2testroom2"
					Color 255, 0, 255
				Case "room2sl"
					Color 0, 255, 255
				Case "room3storage"
					Color 100, 100, 100
				
				;Other
				Case "checkpoint1", "checkpoint2" 
					Color 255, 105, 180
					
				Default 
					Color 255, 255, 255
			End Select
		EndIf
		
		Rect(((18 - (r\x / 8)) * cellHeight), ((r\z / 8) * cellHeight), cellHeight, cellHeight, 1)
	Next

End Function
	
	
	
	
	
	
	
	