Include "Source Code/Flop/flopFunctions.bb"
Include "Source Code/Flop/practice_menu_console.bb"

Enum MenuScreens

	HOME_SCREEN = 0
	CHEAT_SCREEN
	ITEM_SCREEN
	TELEPORT_SCREEN
	ACHIEVEMENT_SCREEN
	NPC_SCREEN
	CUSTOM_SCREEN
	CONSOLE_SCREEN
	
	MENU_SCREENS_AMOUNT

End Enum

Function CreatePracticeMenuSideBar(m.PracticeMenu)
	;REMEMBER, WE DO NOT DRAW FROM THE (X,Y) POSITION OF THE MENU	

	Local startX = m\padding
	Local startY% = m\headerRect\height + m\padding

	;Local FirstButton = ui_do_button%(m, "Teleport", startX, startY, m\buttonWidth, m\buttonHeight)
	;If FirstButton Then
	;	TeleportPlayer("room2ccont")
	;Endif

	Local HomeButton = ui_do_button(m, "Home", startX, startY, m\buttonWidth, m\buttonHeight)
	if HomeButton then
		m\activeScreen = HOME_SCREEN
	endif

	startY = startY + m\padding + m\buttonHeight
	
	Local CheatButton = ui_do_button%(m, "Cheats", startX, startY, m\buttonWidth, m\buttonHeight)
	if CheatButton Then
		m\activeScreen = CHEAT_SCREEN
	Endif

	startY = startY + m\padding + m\buttonHeight
	
	Local ItemButton% = ui_do_button(m, "Items", startX, startY, m\buttonWidth, m\buttonHeight)
	if ItemButton Then
		m\activeScreen = ITEM_SCREEN
	endif

	startY = startY + m\padding + m\buttonHeight
	
	Local TeleportScreen = ui_do_button(m, "Map", startX, startY, m\buttonWidth, m\buttonHeight)
	if TeleportScreen then
		m\activeScreen = TELEPORT_SCREEN
	endif
	
	startY = startY + m\padding + m\buttonHeight
	
	Local AchievementScreen = ui_do_button(m, "Achievements", startX, startY, m\buttonWidth, m\buttonHeight)
	if AchievementScreen then
		m\activeScreen = ACHIEVEMENT_SCREEN
	endif

	startY = startY + m\padding + m\buttonHeight
	
	Local NpcScreen = ui_do_button(m, "NPCs", startX, startY, m\buttonWidth, m\buttonHeight)
	if NpcScreen then
		m\activeScreen = NPC_SCREEN
	endif
	
	startY = startY + m\padding + m\buttonHeight

	Local customScreen = ui_do_button(m, "Custom", startX, startY, m\buttonWidth, m\buttonHeight)
	if customScreen then
		m\activeScreen = CUSTOM_SCREEN
	endif

	startY = startY + m\padding + m\buttonHeight
	
	Local errorColor% = 0
	if m\console\err then
		errorColor = 255
	endif
	Local ConsoleScreen = ui_do_button(m, "Console", startX, startY, m\buttonWidth, m\buttonHeight, -1, errorColor, 0, 0)
	if ConsoleScreen then
		FlushKeys()
		m\activeScreen = CONSOLE_SCREEN
	endif

	startX = m\rect\width - m\buttonWidth/2
	startY = m\rect\height - m\buttonHeight
	Local QuitButton = ui_do_button%(m, "QUIT", startX, startY, m\buttonWidth/2, m\buttonHeight)
	if QuitButton then
		QuitGame()
	endif 

	;So when we hit tab, we autocomplete instead of changing screens.
	if m\console\autocompleteString = "" and keyhit(15) then ;Tab
		FlushKeys()
		if KeyDown(42) Then ;Shift
			m\activeScreen = m\activeScreen - 1
			if m\activeScreen < HOME_SCREEN then
				m\activeScreen = MENU_SCREENS_AMOUNT - 1
			endif
		else
			m\activeScreen = m\activeScreen + 1
			if m\activeScreen >= MENU_SCREENS_AMOUNT then
				m\activeScreen = HOME_SCREEN
			endif
		endif
	endif

End Function

Include "Source Code/Achievements.bb"

Function CreatePracticeMenuHomeScreen(m.PracticeMenu)

	Local startX% = m\activeRect\x + m\padding
	Local startY% = m\activeRect\y + m\padding
	
	Local accessCode = ui_do_text(m, "Access Code: " + str(AccessCode), startX, startY, false, false, 255, 255, 255, MenuHeaderFont)
	
	startY = m\activeRect\y + m\padding + (m\activeRect\height * 0.10)
	
	Local AchievementCount = ui_do_text(m, "Achievements: " + GetUnlockedAchievmentsAmount() + "/" + str(MAXACHIEVEMENTS), startX, startY, false, false, 255, 255, 255, MenuHeaderFont)
	
	startY = m\activeRect\y + m\padding + (m\activeRect\height * 0.20)

	Local omniChance = ui_do_text(m, "Omni chance: " + str(CalculateOmniChance(GetUnlockedAchievmentsAmount())) + "%", startX, startY, false, false, 0, 0, 255, MenuHeaderFont)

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

	startX = startX + m\buttonWidth + m\padding
	
	InfiniteStamina = ui_do_button(m, "Inf Stam", startX, startY, m\buttonWidth, m\buttonHeight, InfiniteStamina)
	
	startX = startX + m\buttonWidth + m\padding
	
	NoTarget = ui_do_button(m, "Notarget", startX, startY, m\buttonWidth, m\buttonHeight, NoTarget)

End Function

Function CreatePracticeMenuItemScreen(m.PracticeMenu)

	Local startX% = m\activeRect\x
	Local startY% = m\activeRect\y

	DebugHUD = ui_do_tick_text%(m, DebugHUD, "Test Tick Text", startX, startY, MenuHeaderFont)

End Function

Function CreatePracticeMenuTeleportScreen(m.PracticeMenu)

	;I envision a 2d layout of the map (like the 'showmap' command does), and we can click
	;on each room to teleport to it.
	;DrawMapForMenu(m)
	Local startX = Round(m\activeRect\x + (m\activeRect\width * 0.75))
	Local startY = m\activeRect\y + (m\activeRect\height * 0.05)
	
	Local HeaderText = ui_do_text(m, "Click on a room for info.", startX, startY, true, true, 255, 255, 255, MenuHeaderFont)
	
	startY = m\activeRect\y + (m\activeRect\height * 0.15)
	
	Local drawingReturn% = ui_do_drawing(m, @UpdateMapForMenu, @DrawMapForMenu)
	if m\selectedRoom <> null then
		Local nameText% = ui_do_text(m, m\selectedRoom\RoomTemplate\Name, startX, startY, true, true, 255, 255, 255, MenuHeaderFont)

		startY = startY + (m\activeRect\height * 0.10)
		
		startX = startX - (m\buttonWidth/2)
		
		Local teleportButton% = ui_do_button(m, "Teleport", startX, startY, m\buttonWidth, m\buttonHeight)
		if teleportButton then
			TeleportPlayer(m\selectedRoom)
		endif
	endif

End Function

Function UpdateMapForMenu(m.PracticeMenu)
	;Instead of dividing by 19 we should multiply by a scale factor.
	Local cellHeight% = m\activeRect\width * 0.025;float(Round((float(m\activeRect\width) / 2.0) / 19.0))
	
	Local selectedRoom.Rooms
	
	For r.Rooms = Each Rooms
		;Local cellHeight% = int(floor((m\activeRect\width / 2) / 19))
		Local cellX% = Round(float(m\padding)/2.0 + float(m\activeRect\x) + ((18 - Float(r\x / 8.0)) * cellHeight))
		Local cellY% = Round(float(m\padding)/2.0 + float(m\activeRect\y) + ((r\z / 8.0) * cellHeight))				
		
		if MouseInMenuTranslated(m, cellX, cellY, int(cellHeight), int(cellHeight)) then
			if MouseHit1 then
				m\selectedRoom = r
			endif
		else
			;Rect(cellX, cellY, cellHeight, cellHeight, 1)
		endif
	Next
	
End Function

Function DrawMapForMenu(m.PracticeMenu)

	Local cellHeight% = m\activeRect\width * 0.025;float(Round((float(m\activeRect\width) / 2.0) / 19.0))
	;debuglog((m\activeRect\width/2)/18) + " : " + (float(m\activeRect\width)/2)/18
	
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
		
		;Local cellHeight% = int(floor((m\activeRect\width / 2) / 19))
		Local cellX% = Round(float(m\padding)/2.0 + float(m\activeRect\x) + ((18 - Float(r\x / 8.0)) * cellHeight))
		Local cellY% = Round(float(m\padding)/2.0 + float(m\activeRect\y) + ((r\z / 8.0) * cellHeight))				

		Rect(cellX, cellY, cellHeight, cellHeight, 1)
	Next
	
	;THIS DOES NOT DRAW THE SHADER IN THE RIGHT SPOT ON DIFFERENT RESOLUTIONS
	;IT IS BECAUSE I AM HARD-CODING THE GAME RESOLUTION IN THE SHADER FILE!!!!
	if m\selectedRoom <> null then
		SetBuffer(ImageBuffer(MenuImage))
		ClsColor(0, 0, 0)
		cls
		MaskImage(MenuImage, 0, 0, 0)
		Local cX% = Round(float(m\padding)/2.0 + float(m\activeRect\x) + ((18 - Float(m\selectedRoom\x / 8.0)) * cellHeight))
		Local cY% = Round(float(m\padding)/2.0 + float(m\activeRect\y) + ((m\selectedRoom\z / 8.0) * cellHeight))
		;Rect(cX, cY, cellHeight, cellHeight, 1)
		
		SetBuffer(TextureBuffer(MenuTexture))
		SetEffectFloat(shader2\shader, "Time", float(FlopTimerGetElapsedTime()/1000.0))
		SetEffectFloat(shader2\shader, "CellX", float(cX))
		SetEffectFloat(shader2\shader, "CellY", float(cY))
		SetEffectFloat(shader2\shader, "CellSize", float(cellHeight))
		Set2DEffect(shader2\shader)
		DrawImage(MenuImage, 0, 0)
		Clear2DEffect()
	endif

End Function

const cols% = 7

Function CreatePracticeMenuAchievementScreen(m.PracticeMenu)
	
	;Local temp = ui_do_text(m, "test text amongus sex blyat", startX, startY, false, false, 0, 255, 255, MenuHeaderFont)

	;DrawImage(AchvIMG(Achv008),startX, startY)
	Local i% = ui_do_drawing(m, @UpdateAchievementsForAchievementMenu, @DrawAchievementsForAchievementMenu)
	
	Local achvSize% = ImageWidth(AchvIMG(Achv008))

	;This is right after the right-most achievement image is drawn + padding
	Local startX = m\activeRect\x + m\padding*(cols) + achvSize*cols
	startX = startX + ((m\rect\width-startX)/2)
	
	Local startY = m\activeRect\y + (m\activeRect\height * 0.10)
	
	Local ed% = ui_do_text(m, "Click to toggle achievement", startX, startY, true, true, 255, 255, 255, MenuHeaderFont)

	startY = startY + (m\activeRect\height * 0.10)

	Local achvCount% = ui_do_text(m, "Achievements: " + GetUnlockedAchievmentsAmount() + "/" + str(MAXACHIEVEMENTS), startX, startY, true, true, 255, 255, 255, MenuHeaderFont)

	startY = startY + (m\activeRect\height * 0.10)
	
	Local omniChance = ui_do_text(m, "Omni chance: " + str(CalculateOmniChance(GetUnlockedAchievmentsAmount())) + "%", startX, startY, true, true, 0, 0, 255, MenuHeaderFont)

	startY = startY + (m\activeRect\height * 0.10)

	Local halfButton% = m\buttonWidth
	startX = startX - halfButton
	Local unlockMost% = ui_do_button(m, "Unlock 33/37", startX, startY, m\buttonWidth*2, m\buttonHeight*2)
	if unlockMost then
		for i% = 0 to MAXACHIEVEMENTS-1
			if i = Achv055 Or i = AchvConsole Or i = AchvKeter or i = AchvOmni then 
				Achievements(i) = false
			else
				Achievements(i) = true
			endif
		next
	endif
	
	startY = startY + (m\activeRect\height * 0.15)
	Local unlockAll% = ui_do_button(m, "Unlock All", startX, startY, m\buttonWidth*2, m\buttonHeight*2)
	if unlockAll then
		for i% = 0 to MAXACHIEVEMENTS-1
			Achievements(i) = true
		next
	endif
	
	startY = startY + (m\activeRect\height * 0.15)
	Local lockAll% = ui_do_button(m, "Lock All", startX, startY, m\buttonWidth*2, m\buttonHeight*2)
	if lockAll then
		for i% = 0 to MAXACHIEVEMENTS-1
			Achievements(i) = false
		next
	endif
End Function

Function UpdateAchievementsForAchievementMenu(m.PracticeMenu)

	Local startX% = m\activeRect\x
	Local startY% = m\activeRect\y + m\padding
	
	Local achvSize% = ImageWidth(AchvIMG(Achv008))
	
	for i% = 0 to MAXACHIEVEMENTS-1

		Local remainder% = i Mod cols

		if remainder = 0 then
			startX = m\activeRect\x + m\padding
		else
			startX = startX + m\padding + achvSize
		endif
		
		if remainder = 0 and i <> 0 then
			startY = startY + m\padding + achvSize
		endif
		
		if MouseInMenuTranslated(m, startX, startY, achvSize, achvSize) then
			if MouseHit1 then
				Achievements(i) = Not Achievements(i)
			endif
		endif
	next

End Function

Function DrawAchievementsForAchievementMenu(m.PracticeMenu)

	Local startX% = m\activeRect\x
	Local startY% = m\activeRect\y + m\padding
	
	Local achvSize% = ImageWidth(AchvIMG(Achv008))
	
	for i% = 0 to MAXACHIEVEMENTS-1

		Local remainder% = i Mod cols

		if remainder = 0 then
			startX = m\activeRect\x + m\padding
		else
			startX = startX + m\padding + achvSize
		endif
		
		if remainder = 0 and i <> 0 then
			startY = startY + m\padding + achvSize
		endif
		
		DrawImage(AchvIMG(i), startX, startY)
		
		if Achievements(i) then
			Color(0, 255, 0)
		else
			Color(255, 0, 0)
		endif
		Rect(startX, startY, achvSize, achvSize, false)
	next

End Function
	
Function CreateNpcScreen(m.PracticeMenu)

	Local startX% = m\activeRect\x + m\padding
	Local startY% = m\activeRect\y + m\padding
	
	

End Function

Function CreatePracticeMenuConsoleScreen(m.PracticeMenu)	
	;Local drawingReturn% = ui_do_drawing(m, @UpdateMapForMenu, @DrawMapForMenu)
	Local drawingReturn% = ui_do_drawing(m, @UpdatePracticeMenuConsoleScreen, @DrawFlopCommands)
		
	
End Function

Function UpdatePracticeMenuConsoleScreen(m.PracticeMenu)

	if m\console\err then m\console\err = false

	Local startX% = m\activeRect\x + m\padding
	Local startY% = m\activeRect\y + m\padding

	AASetFont(MenuFont\font)

	BuildConsoleInputString(m, m\console)

	if m\console\outputLineAmount > CONSOLE_MAX_LINE_AMOUNT then
		m\console\scroll = m\console\scroll + MouseZSpeed()
		;debuglog("SCROLL: " + m\console\scroll + " LINES: " + m\console\outputLineAmount)
		;Clamp the top of console commands.
		if m\console\scroll > 0 then
			m\console\scroll = 0
		;Only show the last output line if scrolled all the way down.
		else if Abs(m\console\scroll) > m\console\outputLineAmount-1 then
			m\console\scroll = -m\console\outputLineAmount+1
		endif
		debuglog("OUTPUT LINES: " + str(m\console\outputLineAmount) + " SCROLL: " + str(m\console\scroll))
	endif	
	
	startX = m\activeRect\x
	startY = m\activeRect\y + m\activeRect\height - m\buttonHeight
	Local clear% = ui_do_button(m, "Clear", startX, startY, m\buttonWidth/2, m\buttonHeight)
	if clear then
		ClearConsole(m\console)
	endif
	
	if MouseHit2 then
		AddToCommandHistory(m, "here i am hitting mouse2: " + str(FlopMillisecs()))
	endif
	
	;We should set the amount of characters that we want to have per line,
	;like we do with number of total lines displayed at once.
	;This will allow us to specify how many lines a single command will take up,
	;and then we can scroll the entire command, instead of each line of a multi-line
	;command message.
	
End Function

Global doPick% = false
Global pickTime% = Millisecs()
Global pickText$ = ""
Global pickMarker% = CreateSphere(12)
Global pickX#, pickY#, pickZ#
ScaleEntity(pickMarker, .12, .12, .12)
;EntityColor(pickMarker, 0, 255, 0)
EntityFx(pickMarker, 1)
EntityOrder(pickMarker, -100)
EntityPickMode(pickMarker, 0)
;HideEntity(pickMarker)

Global pickDistance# = 3.0
Global pickSliderAmount# = 0.1

global teleport173% = false
Global teleportTimer# = 1.0
Global teleportTimerIncrements# = 0.5
Global teleportTime% = 0
Global teleportFront% = false
Global debugBall% = false

Function CreatePracticeMenuCustomScreen(m.PracticeMenu)

	Local startX% = m\activeRect\x + m\padding
	Local startY% = m\activeRect\y + m\padding

	;Local omniChance = ui_do_text(m, "Omni chance: ", startX, startY, true, true, 0, 0, 255, MenuHeaderFont)
	Local text173% = ui_do_text(m, "173", startX, startY, false, false, 255, 255, 255, MenuHeaderFont)

	AASetFont(Menufont\font)
	startY% = m\activeRect\y + m\activeRect\height * 0.10

	Local s$ = "Teleport every " + str(teleportTimer) + " seconds"
	Local sw% = AAStringWidth(s) + m\padding
	
	ui_do_text(m, s, startX, startY)
	
	startY% = m\activeRect\y + m\activeRect\height * 0.15
	
	Local increase% = ui_do_button(m, "Increase", startX, startY, m\buttonWidth, m\buttonHeight)
	if increase then
		teleportTimer = teleportTimer + teleportTimerIncrements
	endif
	startX = startX + m\buttonWidth + m\padding
	Local decrease% = ui_do_button(m, "Decrease", startX, startY, m\buttonWidth, m\buttonHeight)
	if decrease then
		teleportTimer = teleportTimer - teleportTimerIncrements
		if teleportTimer < teleportTimerIncrements then
			teleportTimer = teleportTimerIncrements
		endif
	endif
	
	startX = m\activeRect\x + m\padding
	
	startY = startY + (m\activeRect\height * 0.10)
	if teleport173 then
		Local remainingTime# = float(float(Millisecs()) - teleportTime)/1000.0
		remainingTime = teleportTimer - remainingTime
		ui_do_text(m, "Time until teleport: " + str(remainingTime), startX, startY)
	else
		ui_do_text(m, "Time until teleport: ", startX, startY)
	endif
	Local scroll% = MouseZSpeed()
	pickDistance = pickDistance + (pickSliderAmount * float(scroll))
	if pickDistance < 0.0 then pickDistance = 0.0

	startY = startY + (m\activeRect\height * 0.08)
	ui_do_text(m, "Scroll to change distance by " + str(pickSliderAmount), startX, startY)	

	startY = startY + (m\activeRect\height * 0.08)
	ui_do_text(m, "Distance: " + str(pickDistance), startX, starty)

	startY = startY + (m\activeRect\height * 0.08)
	s = "Continuous teleport"
	sw = AAStringWidth(s) + m\padding
	teleport173% = ui_do_button(m, s, startX, startY, sw, m\buttonHeight, teleport173)
	
	startY = startY + (m\activeRect\height * 0.10)
	debugBall = ui_do_button(m, "Debug ball", startX, startY, m\buttonWidth, m\buttonHeight, debugBall)
	if debugBall then
		ShowEntity(pickMarker)
	else
		HideEntity(pickMarker)
	endif
	
	startY = startY + (m\activeRect\height * 0.10)
	teleportFront = ui_do_button(m, "Forwards", startX, startY, m\buttonWidth, m\buttonHeight, teleportFront)
	
	startY = startY + (m\activeRect\height * 0.10)
	ui_do_text(m, pickText, startX, startY)
	
	if teleport173 or debugBall then
		do_flop_function(@do_temp_pick)
	endif
	
End Function
	
Function do_temp_pick()
	;Don't bother doing this because Camera is never reset to 0
	;if Camera = 0 then return
	
	if (Not debugBall) and (Not teleport173) then
		return
	endif
	
	Local ox# = EntityX(Camera, True)
	Local oy# = EntityY(Camera, True)
	Local oz# = EntityZ(Camera, True)
	
	Local sign# = 0.0
	if teleportFront then
		sign = 1.0
	else
		sign = -1.0
	endif
	
	TFormVector(0, 0, pickDistance * sign, Camera, 0)
	
	pickX = TFormedX()
	pickY = TFormedY()
	pickZ = TFormedZ()
	
	Local lp = LinePick(ox, oy, oz, pickX, pickY, pickZ)
	
	if lp then
		pickX = PickedX()
		pickY = PickedY()
		pickZ = PickedZ()
	else
		TformPoint(0, 0, pickDistance * sign, Camera, 0)
		pickX = TFormedX()
		pickY = TFormedY()
		pickZ = TFormedZ()
	endif	
	
	;Local e% = EntityPick(Camera, pickDistance)
	;if e then
		;SetEffectFloat(shader\shader, "Time", float(FlopTimerGetElapsedTime()/1000.0))
		;pickX = PickedX()
		;pickY = PickedY()
		;pickZ = PickedZ()
		;;EntityColor(pickMarker, 255, 255, 255)
		;;PositionEntity(pickMarker, pickX, pickY, pickZ)
	;else
		;pickText = "Nothing picked"
		;TFormPoint(0, 0, pickDistance, Camera, 0)
		;pickX = TFormedX()
		;pickY = TFormedY()
		;pickZ = TFormedZ()
		;;PositionEntity(pickMarker, TFormedX(), TFormedY(), TFormedZ())
		;;EntityColor(pickMarker, 255, 0, 0)
		;;HideEntity(pickMarker)
	;endif
	
	if debugBall then
		PositionEntity(pickMarker, pickX, pickY, pickZ)
	endif
	
	if teleport173 then
		if float(Millisecs() - teleportTime) > teleportTimer*1000.0 then
			teleportTime = Millisecs()
			PositionEntity(Curr173\collider, pickX, EntityY(Collider, true)+0.1, pickZ)
			PointEntity(Curr173\collider, Camera)
			ResetEntity(Curr173\collider)
		endif
	endif
	pickText = "X: " + str(pickX) + " Y: " + str(pickY) + " Z: " + str(pickZ)
	return
end function
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	