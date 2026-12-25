Include "Source Code/Flop/flopFunctions.bb"
Include "Source Code/Flop/practice_menu_screens.bb"
Include "Source Code/Flop/practice_ui.bb"
Include "Source Code/Flop/flopFonts.bb"
Include "Source Code/Flop/flopShaders.bb"
Include "Source Code/Flop/practice_menu_console.bb"
Include "Source Code/Flop/string_split.bb"

Type PracticeMenu

    field rect.Rectangle
    field storedX%
    field storedY%

	field savedMouseX%
	field savedMouseY%

    field r%
    field g%
    field b%

	field activeScreen%
	field activeRect.Rectangle

	field menuWidth#
	field menuHeight#

    field headerRect.Rectangle
    field headerText$
    field headerR%
    field headerG%
    field headerB%
    field headerIsHot% ;Hovering
    field headerIsActive ;Clicking on header
    field headerMX%
    field headerMY%

	field pixelX%
	field pixelY%

    field menuIsHot = false

	field UIID%
    field buttons.FlopButton
    field hotUIID%
    field hotUIIDLastFrame%
    field activeUIID%
    field activeUIIDLastFrame%
    
    field buttonWidth%
    field buttonHeight%
    field padding%

	field texts.FlopText
	
	field drawings.FlopDrawing
	
	field ticks.FlopTick
	
	field selectedRoom.Rooms
	
	field console.FlopConsole
end type

Function CreatePracticeMenu.PracticeMenu(x%, y%, width%, height%)
    Local m.PracticeMenu = new PracticeMenu
    m\rect = new Rectangle
    m\headerRect = new Rectangle

	;This is relative to the texture, NOT the position of the menu.
    m\rect\x = x
    m\rect\y = y
    m\rect\width = width
    m\rect\height = height

	m\savedMouseX = 0
	m\savedMouseY = 0

    m\r = 30
    m\g = 30
    m\b = 30

	m\activeScreen = HOME_SCREEN

	m\menuWidth#  = 2.0
	m\menuHeight# = 1.0

    m\headerRect\x = m\rect\x
    m\headerRect\y = m\rect\y
    m\headerRect\width = m\rect\width
    m\headerRect\height = int(m\rect\height / 10)
    m\headerText = "Here is the header text yippee!"

    ;Local buttonWidth% = m\rect\width / 4
    ;Local buttonHeight% = m\rect\height / 10

    ;m\buttons = CreateFlopButton("Amongus", m\rect\x, startY, buttonWidth, buttonHeight)
    ;m\buttons\xOffset = m\buttons\rect\x - m\rect\x
    ;m\buttons\yOffset = m\buttons\rect\y - m\rect\y

	;m\buttons = CreateFlopButton("GAY SEX", m\rect\x + buttonWidth + 10, startY, buttonWidth, buttonHeight)
    ;m\buttons\xOffset = m\buttons\rect\x - m\rect\x
    ;m\buttons\yOffset = m\buttons\rect\y - m\rect\y

	m\UIID = 0
    m\hotUIID = 0
    m\hotUIIDLastFrame = 0
    
    m\activeUIID = 0
    ;m\activeButtonIDLastFrame = 0

	m\buttonWidth = int(m\rect\width / 10)
	m\buttonHeight = int(m\rect\height / 20)
	m\padding = Int(Floor(m\rect\height * 0.02))

	m\activeRect = New Rectangle
	m\activeRect\x = m\padding * 2 + m\buttonWidth
	m\activeRect\y = m\headerRect\height + m\padding
	m\activeRect\width = m\rect\width - m\activeRect\x
	m\activeRect\height = m\rect\height - m\activeRect\y

	CreateAllFlopShaders(m)
	CreateAllFlopFonts()

	m\console = CreateFlopConsole(m)
	FlopConsoleAlert(m, "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaAAAAAAAAAAAAAAAAAAAAAAAA", CONSOLE_ERROR)
	FlopConsoleAlert(m, "this text should be yellow or somrthing", CONSOLE_WARNING)
	for i = 0 to 5
		AddToCommandHistory(m, str(i) + ": " + Str(FlopMillisecs()))
	next

    return m
end function

Function DeletePracticeMenu(m.PracticeMenu)
	if m = null then return
    delete m\rect
    delete m\headerRect
    delete m\activeRect
    For m\buttons = Each FlopButton
        DeleteFlopButton(m\buttons)
	Next
	
	For m\texts = each FlopText
		DeleteFlopText(m\texts)
	next
	
	For m\drawings = each FlopDrawing
		DeleteFlopDrawing(m\drawings)
	next
	
	For m\ticks = each FlopTick
		DeleteFlopTick(m\ticks)
	next
	
	DeleteAllFlopShaders()
	
	DeleteAllFlopFonts()
	
	DeleteFlopConsole(m\console)
	
	DeleteAllSplitStrings()
	
	DeleteFlopFunctions()
	
	FreeTexture(FlopWatermarkTexture)
	FlopWatermarkTexture = 0
	
    delete m
end function

Global BindToPlayer% = true

Function UpdatePracticeMenu(m.PracticeMenu)	
	
	;if keyhit(203) then ;left arrow		
		;FlopFontMultiplier = FlopFontMultiplier - 0.01
		;if FlopFontMultiplier <= 0.0 then
			;FlopFontMultiplier = 0.01
		;endif
		;ReloadFlopFont(MenuFont, int(MenuTextureHeight * FlopFontMultiplier))
		;CreateConsoleMsg("FontMultiplier-: " + str(FlopFontMultiplier))		
	;else if keyhit(205)		
		;FlopFontMultiplier = FlopFontMultiplier + 0.01
		;ReloadFlopFont(MenuFont, int(MenuTextureHeight * FlopFontMultiplier))
		;CreateConsoleMsg("FontMultiplier+: " + str(FlopFontMultiplier))
	;endif
	
	if keyhit(56) then ;left alt
		PracticeMenu = Not PracticeMenu
		
		;TEMPORARY -> REMOVE
		For snd.Sound = Each Sound
			For i = 0 To 31
				If snd\channels[i]<>0 Then
					StopChannel snd\channels[i]
				EndIf
			Next
		Next
		
		For e.Events = Each Events
			If e\EventName = "alarm" Then 
				If e\room\NPC[0] <> Null Then RemoveNPC(e\room\NPC[0])
				If e\room\NPC[1] <> Null Then RemoveNPC(e\room\NPC[1])
				If e\room\NPC[2] <> Null Then RemoveNPC(e\room\NPC[2])
				
				FreeEntity e\room\Objects[0] : e\room\Objects[0]=0
				FreeEntity e\room\Objects[1] : e\room\Objects[1]=0
				PositionEntity Curr173\Collider, 0,0,0
				ResetEntity Curr173\Collider
				ShowEntity Curr173\obj
				RemoveEvent(e)
				Exit
			EndIf
		Next
		
		if PracticeMenu Then
			if 0;Menu3D = 0 Then
				Menu3D = CreateRectangleMesh(m\menuWidth, m\menuHeight)
				EntityColor(Menu3D, 255, 255, 255)
				EntityFx(Menu3D, 1 + 8)
				EntityPickMode(Menu3D, 2)
			EndIf

			if MenuTexture = 0 Then
				;MenuTexture = CreateTexture(m\rect\width, m\rect\height, 1 + 16 + 256 + 1024) ;yea idk
				MenuTexture = CreateTexture(m\rect\width, m\rect\height, 1 + 16 + 32)
				;TextureFilter("MenuTexture", 1 + 2 + 1024)
				TextureBlend(MenuTexture, 1)
				;EntityTexture(Menu3D, MenuTexture)
				SetEffectTexture(shader\shader, "myRect", MenuTexture)
				;SetEntityEffect(Menu3D, shader\shader)
				FlopTimerSetStartTimeToNow()
			EndIf		
			
			If MenuImage = 0 Then
				MenuImage = CreateImage(m\rect\width, m\rect\height)
			endif
			;Restore mouse position when the open the menu.
			if (m\savedMouseX <> 0 and m\savedMouseY <> 0) then
				MoveMouse(m\savedMouseX, m\savedMouseY)
			endif
			
			if ButtonImage = 0 then
				ButtonImage = CreateImage(m\buttonWidth, m\buttonHeight)
			endif
			
			if FlopWatermarkTexture = 0 then
				FlopWatermarkTexture = LoadTexture("pic3.jpg")
				if EntityExist(pickMarker) then
					EntityTexture(pickMarker, FlopWatermarkTexture)
				endif
				;EntityColor(pickMarker, 255, 255, 255)
			endif
			if Not EntityExist(pickMarker) then
				pickMarker = CreateSphere(12)
				EntityTexture(pickMarker, FlopWatermarkTexture)
				EntityColor(pickMarker, 255, 255, 255)
			endif
			;SetEntityEffect(pickMarker, shader\shader)
			
			FlushKeys()
			FlushMouse()
			MouseZSpeed() ;Do this because FlushMouse doesn't clear it.
			
		else
			;Save mouse position when we close the menu.
			m\savedMouseX = MouseX()
			m\savedMouseY = MouseY()
		EndIf
		
		;BindToPlayer = not BindToPlayer
		;if BindToPlayer then
		;	EntityParent(Menu3D, Collider, false)
		;	PositionEntity(Menu3D, 0.0, -0.15, 1.5)
		;	RotateEntity(Menu3D, 0, 0, 0)
		;	ShowEntity(Menu3D)
		;else
		;	EntityParent(Menu3D, 0, true)
		;endif
		;
		;Maybe another time...
		
	endif
	
	if not PracticeMenu then return		
	
	If 0;Keyhit(38) Then ;L		
		PositionMenu()
	EndIf
	
	;Local floatDistance# = 0.00025
	;PositionEntity(Menu3D, EntityX(Menu3D), EntityY(Menu3D) + (sin(FlopMillisecs()/15)) * floatDistance, EntityZ(Menu3D))
	;MoveEntity(Menu3D, 0, Sin(MilliSecs2() / 10) * floatDistance, 0)
	
	;if EntityDistance(Collider, Menu3D) > 2.0 Then Return		
	
	;Local pick = CameraPick(Camera, MonitorWidth/2, MonitorHeight/2)
	
	if 0;pick = Menu3D then
		Local hitX# = PickedX()
		Local hitY# = PickedY()
		Local hitZ# = PickedZ()
		
		TFormPoint(hitX, hitY, hitZ, 0, Menu3D)
		Local x# = TFormedX()
		Local y# = TFormedY()
		
		Local tWidth = m\rect\width
		Local tHeight = m\rect\height
		
		Local pWidth = m\menuWidth
		Local pHeight = m\menuHeight
		
		Local pixelX = Int((x + (pWidth / 2.0)) / pWidth * tWidth)
		Local pixelY = Int(((pHeight / 2.0) - y) / pHeight * tHeight)
		
		m\pixelX = pixelX
		m\pixelY = pixelY
		
		;Debuglog("HIT AT: " + str(pixelX) + " : " + str(pixelY))
	Else
		;return ; We picked something that isn't the menu.
	endif

	;Clear the buttons because we are doing immediate ui.
	For m\buttons = Each FlopButton
		DeleteFlopButton(m\buttons)
	Next
	For m\texts = Each FlopText
		DeleteFlopText(m\texts)
	next
	For m\drawings = Each FlopDrawing
		DeleteFlopDrawing(m\drawings)
	next
	For m\ticks = Each FlopTick
		DeleteFlopTick(m\ticks)
	next
	
	DeleteFlopFunctions()
	
	m\buttons = null
	m\texts = null
	m\UIID = 0
	
	if (not MouseDown1) and (not MouseReleased1) then
		m\activeUIID = 0
	endif
	
	m\hotUIIDLastFrame = m\hotUIID
	m\hotUIID = 0
	;m\activeButtonIDLastFrame = m\activeButtonID
	;m\activeButtonID = 0

    m\menuIsHot = MouseInRect(m\rect)
    m\headerIsHot = MouseInRect(m\headerRect);(PointInRect(m\pixelX, m\pixelY, m\headerRect);MouseInRect(m\headerRect) 

    If m\headerIsHot and MouseHit1 Then
        ;Click on header
        m\headerIsActive = true
        m\headerMX = MouseX()
        m\headerMY = MouseY()    
        m\storedX = m\rect\x
        m\storedY = m\rect\y
    else if m\headerIsActive and MouseDown1 then
        ;Dragging header around
        Local mx% = MouseX()
        Local my% = MouseY()

        ;Distance mouse moved since first click
        Local mdx% = mx - m\headerMX
        Local mdy% = my - m\headerMY

        m\rect\x = m\storedX + mdx
        m\rect\y = m\storedY + mdy
        m\headerRect\x = m\rect\x
        m\headerRect\y = m\rect\y

        ;Fix button position when dragging
        For m\buttons = each FlopButton
            m\buttons\rect\x = m\rect\x + m\buttons\xOffset
            m\buttons\rect\y = m\rect\y + m\buttons\yOffset
        Next


    elseif m\headerIsActive and (Not MouseDown1) Then
        ;Released header    
        m\headerIsActive = false        
    endif
	
	;This draws the parts of the menu that never change.
	CreatePracticeMenuSideBar(m)
	
	;Here we should choose which screen to draw.
	Select(m\activeScreen)
		case HOME_SCREEN:
			CreatePracticeMenuHomeScreen(m)
		case CHEAT_SCREEN:
			CreatePracticeMenuCheatScreen(m)
		case TELEPORT_SCREEN:
			CreatePracticeMenuTeleportScreen(m)
		case ACHIEVEMENT_SCREEN:
			CreatePracticeMenuAchievementScreen(m)
		case ITEM_SCREEN:
			CreatePracticeMenuItemScreen(m)
		case CONSOLE_SCREEN:
			CreatePracticeMenuConsoleScreen(m)
		case CUSTOM_SCREEN:
			CreatePracticeMenuCustomScreen(m)
		default
			;CreateConsoleMsg("UNKNOWN ACTIVE SCREEN -> ID: " + str(m\activeScreen))
			;Debuglog("UNKNOWN ACTIVE SCREEN -> ID: " + str(m\activeScreen))
	end select

    ;UpdateButtons(m)

End Function


Function DrawPracticeMenu(m.PracticeMenu)

	;AN IMPORTANT NOTE WHEN DRAWING TO THE MENU
	;
	;EVERYTHING WE DRAW DEPENDS ON THE MENU BEING OUR ENTIRE CANVAS
	;MEANING THAT 0,0 WOULD BE THE TOP LEFT OF THE CANVAS
	;WE MUST DRAW EVERYTHING RELATIVE TO THAT,
	;AND NOT TO THE POSITION OF THE MENU ON SCREEN + WHATEVER COORDINATES.
	;WE SHOULD NEVER HAVE TO DO x = m\rect\x + (coordinate of ui element) TO POSITION OUR UI ELEMENTS.
	;IT SHOULD JUST BE x = (coordinate of ui element)!!!!!!!!!!!!!!!!!!
	
	if MenuTexture = 0 Then Return
	
	;Check if shader file(s) got edited, then re-load them.
	Local sft% = FileTime(ShaderFolderPath)
	;DebugLog("EDIT TIME: " + str(sft))
	If ShaderFolderEditTime <> sft then
		Debuglog("Attempting to reload all shaders...")
		Msg = "Attempting to reload all shaders..."
		MsgTimer = 1 * 70
		ShaderFolderEditTime = sft
		ReloadAllFlopShaders(m)
		;DeleteFlopShader(shader)
		;shader = CreateFlopShader("shader.fx")
		;SetEffectTexture(shader\shader, "myRect", MenuTexture)
		;SetEntityEffect(Menu3D, shader\shader)
	endif
	
	;This kinda look stupid and it is.
	;We can't trigger the graphics to draw with the pixel shader
	;using only the texture, unless we bind it to an entity
	;and a bunch of other crap.
	;DrawImage() however does bind to a pixel shader.
	;For now we are drawing the Menu background onto an image buffer,
	;then switching to the texture buffer and calling DrawImage
	;to draw just that rectangle to the texture buffer, with the pixel shader effects.
	;Passing text through the image buffer seems to slow it down a lot so let's not do that.
	;
	;If we want to use a pixel shader on inidividual elements of the menu,
	;we will probably have to clear the image buffer, draw whatever,
	;and then mask all the undesireable background color with MaskImage,
	;and then call DrawImage onto the texture buffer.
	
	SetBuffer(ImageBuffer(MenuImage))
	ClsColor(30, 30, 30)
	Cls
	Color(70, 70, 70)
	Rect(m\activeRect\x, m\activeRect\y, m\activeRect\width, m\activeRect\height)
	;Menu base rectangle
    ;Color(255, 255, 255)
    ;Rect(0, 0, m\rect\width, m\rect\height)
    ;

    SetBuffer(TextureBuffer(MenuTexture))
    Cls
   	;SetEffectFloat(shader\shader, "Time", float(FlopTimerGetElapsedTime()/1000.0))
    ;Set2DEffect(shader\shader)
    DrawImage(MenuImage, 0, 0)
    ;Clear2DEffect()

    ;Menu base rectangle
    ;Color(m\r, m\g, m\b)
    ;Rect(0, 0, m\rect\width, m\rect\height)

    ;Header outlined rectangle
    Color(255, 0, 0)
    Rect(0, 0, m\headerRect\width, m\headerRect\height, m\headerIsActive)

    ;Header Text
    AASetFont(MenuHeaderFont\font)
    Color(0, 0, 255)
    AAText(int(floor(m\headerRect\width/2)), int(floor(m\headerRect\height / 2)), m\headerText, true, true)

    ;Buttons
    DrawFlopButtons(m)

	;Text
	DrawFlopTexts(m)

	;Drawings
	DrawFlopDrawings(m)

	;Tick Boxes with Text
	DrawFlopTicks(m)
	
	if m\activeScreen = CONSOLE_SCREEN then
		DrawFlopCommands(m)
	endif
	
	;Cursor
	if MouseDown1 Then
		Color(0, 255, 0)
	else
		Color(255, 255, 255)
	endif
	Local radius% = 12
	Local halfRadius% = radius / 2
	;Oval(m\pixelX - halfRadius, m\pixelY - halfRadius, radius, radius, 1)	
	
	Set2DEffect(shader\shader)
	DrawImage(FlopWatermark, 0, 0)
	Clear2DEffect()
	
	;i dont think this is doing anything meaningfull
	SetEffectFloat(shader\shader, "Time", float(FlopTimerGetElapsedTime()/1000.0))
	CopyRect(0, 0, m\rect\width, m\rect\height, m\rect\x, m\rect\y, TextureBuffer(MenuTexture), BackBuffer())


    ;Reset back to white & buffer
    Color 255, 255, 255
    SetBuffer(BackBuffer())
    
    ;Set2DEffect(shader\shader)
    ;DrawImage(MenuImage, m\rect\x, m\rect\y)
    ;Clear2DEffect()
    
End Function

;BUTTONS;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;
Function DrawFlopButtons(m.PracticeMenu)
    For m\buttons = each FlopButton
        Color(m\buttons\r, m\buttons\g, m\buttons\b)
        Local bx% = m\buttons\rect\x;xOffset
        Local by% = m\buttons\rect\y;yOffset

		;debuglog(m\buttons\buttonText)

        ;Local hot% = false
        ;if m\buttons\id = m\hotUIID then 
        ;    hot = true 
        ;endif    
        ;Rect(bx, by, m\buttons\rect\width, m\buttons\rect\height, hot)        
		if m\buttons\toggle <> -1 then
			Local newWidth% = int(m\buttons\rect\width * 0.90)
			Local newHeight = int(m\buttons\rect\height * 0.80)
			
			Local newX = bx + int(m\buttons\rect\width * 0.10) / 2
			Local newY = by + int(m\buttons\rect\height* 0.20) / 2
			
			if m\buttons\toggle then 
				Color(0, 255, 0)
			else
				Color(255, 0, 0)
			endif
			Rect(bx, by, m\buttons\rect\width, m\buttons\rect\height, true)
			Color(m\buttons\r, m\buttons\g, m\buttons\b)
			Rect(newX, newY, newWidth, newHeight, true)
		else
			;Main button rect body
			Rect(bx, by, m\buttons\rect\width, m\buttons\rect\height, true)
			
			;Don't worry about all this fr...
			;SetBuffer(ImageBuffer(ButtonImage))
			;ClsColor(0, 0, 0)
			;Cls
			;SetBuffer(TextureBuffer(MenuTexture))
			;SetEffectFloat(buttonShader\shader, "gTime", float(FlopTimerGetElapsedTime()/1000.0))
			;if ui_element_is_hot(m, m\buttons\id) then
				;SetEffectFloat(buttonShader\shader, "gHover", 1.0)
			;else
				;SetEffectFloat(buttonShader\shader, "gHover", 0.0)
			;endif
			;if m\buttons\id = 1 then
				;SetEffectFloat(buttonShader\shader, "gActive", 1.0)
			;else
				;SetEffectFloat(buttonShader\shader, "gActive", 0.0)
			;endif
			;Set2DEffect(buttonShader\shader)
			;DrawImage(buttonImage, bx, by)
			;Clear2DEffect()
		endif

		if ui_element_is_hot(m, m\buttons\id) then
			Color(0, 255, 0)
			Rect(bx, by, m\buttons\rect\width, m\buttons\rect\height, false)
		endif

        Local bmx% = m\buttons\rect\x + (m\buttons\rect\width / 2)
        Local bmy% = m\buttons\rect\y + (m\buttons\rect\height / 2)
        Color(255, 255, 255)
        
        ;This will cut off the button text if it is wider than the button itself.
        AASetFont(MenuFont\font)
        Local textLength% = AAStringWidth(m\buttons\buttonText)
        if textLength > m\buttons\rect\width then
	        for i = len(m\buttons\buttonText) to 1 Step -1
		        Local sub$ = Left(m\buttons\buttonText, i)		        
		        if AAStringWidth(sub) <= m\buttons\rect\width then
			        m\buttons\buttonText = sub
			        exit
			    endif
	        next
		endif
		Color(m\buttons\textR, m\buttons\textG, m\buttons\textG)
        AAText(Int(bmx), Int(bmy), m\buttons\buttonText, true, true)
    Next
End Function
;BUTTONS;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;

;TEXT;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;
Function DrawFlopTexts(m.PracticeMenu)

	For m\texts = Each FlopText		
		if ui_element_is_hot(m, m\texts\id) then
			Color(0, 0, 255)
			Local xPos = m\texts\rect\x
			Local yPos = m\texts\rect\y
			;if m\texts\cx then
				;Local halfWidth% = m\texts\rect\width/2
				;xPos = xPos - halfWidth
			;endif
			;if m\texts\cy then
				;Local halfHeight% = m\texts\rect\height/2
				;yPos = yPos - halfHeight
			;endif
			Rect(xPos, yPos, m\texts\rect\width, m\texts\rect\height, true)
		endif
		
		Color(m\texts\r, m\texts\g, m\texts\b)
		if m\texts\font <> null then
			AASetFont(m\texts\font\font)
		else 
			AASetFont(MenuFont\font)
		endif
		;Centering of text is done in ui_do_text.
		AAText(int(floor(m\texts\rect\x)), int(floor(m\texts\rect\y)), m\texts\s)
	next

End Function

Function DrawFlopDrawings(m.PracticeMenu)
	for m\drawings = each FlopDrawing
		m\drawings\renderFunc(m)
	next
end function

Function DrawFlopTicks(m.PracticeMenu)
	for m\ticks = Each FlopTick
		Color(0, 0, 255)
		Rect(m\ticks\rect\x, m\ticks\rect\y, m\ticks\rect\width, m\ticks\rect\height, False)
		
		Color(0, 0, 0)
		Rect(m\ticks\tickRect\x, m\ticks\tickRect\y, m\ticks\tickRect\width, m\ticks\tickRect\height, true)
		
		if m\ticks\value then
			Color(255, 255, 255)
			Rect(m\ticks\innerTickRect\x, m\ticks\innerTickRect\y, m\ticks\innerTickRect\width, m\ticks\innerTickRect\height, true)
		endif
		
		if m\ticks\font <> null then
			AASetFont(m\ticks\font\font)
		else
			AASetFont(MenuFont\font)
		endif
		Color(m\ticks\r, m\ticks\g, m\ticks\b)
		AAText(m\ticks\tickRect\x + m\ticks\tickRect\width + m\padding, m\ticks\rect\y, m\ticks\s)
	Next
End Function

Function DrawFlopCommands(m.PracticeMenu)

	Local startX% = m\activeRect\x + m\padding
	Local startY% = m\activeRect\y + m\padding

	AASetFont(MenuFont\font)

	Local vp.Rectangle = m\console\mainRect

	;Main Console Body
	Color(50, 50, 50)
	Rect(vp\x, vp\y, vp\width, vp\height, true)

	viewport(vp\x, vp\y, vp\width, vp\height)

	startY = startY + (m\console\scroll * m\console\lineHeight)

	Local stringSpace% = vp\width

	;Command history
	for m\console\commands = Each FlopCommand
		SetConsoleTextColor(m\console\commands\problem)
		Local width% = AAStringWidth(m\console\commands\command)
		if width > stringSpace then
			Local startIndex% = 1
			Local sub$ = ""
			for i = 1 to len(m\console\commands\command)
				sub$ = Mid(m\console\commands\command, startIndex, i-startIndex+1)
				if AAStringWidth(sub) > stringSpace then
					sub = Mid(m\console\commands\command, startIndex, i-startIndex)
					AAText(startX, startY, sub)
					startY = startY + m\console\lineHeight
					startIndex = i
				endif
			next
			if startIndex+1 <> i then
				AAText(startX, startY, sub)
				startY = startY + m\console\lineHeight
			endif
		else
			AAText(startX, startY, m\console\commands\command)
			startY = startY + m\console\lineHeight
		endif
	next
	
	SetConsoleTextColor(CONSOLE_DEFAULT)
	;viewport(0, 0, GraphicsWidth(), GraphicsHeight())
	
	viewport(m\console\inputRect\x, m\console\inputRect\y, m\console\inputRect\width, m\console\inputRect\height)
	
	;Input Rectangle
	Color(50, 50, 50)
	Rect(m\console\inputRect\x, m\console\inputRect\y, m\console\inputRect\width, m\console\inputRect\height, true)
	
	;Cursor
	Color(255, 255, 255)	
	Rect(m\console\cursor\x + cursorX, m\console\cursor\y, m\console\cursor\width, m\console\cursor\height, true)
	
	;InputText
	Local x% = m\console\inputRect\x + m\padding
	Local y% = m\console\inputRect\y + (m\padding/2)
	AAText(x, y, m\console\inputString)
	
	viewport(0, 0, GraphicsWidth(), GraphicsHeight())
	
end function










