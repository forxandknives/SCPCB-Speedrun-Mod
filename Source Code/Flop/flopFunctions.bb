Include "Source Code/Flop/practice.bb"

Global MenuTextureWidth%  = 2048
Global MenuTextureHeight% = 1024


Type Rectangle
    field x%
    field y%
    field width%
    field height%
End type

Type FlopButton
    field id%

    ;The offset is  the XY positon of the button relative to the current position
    ;that the menu rect is in. Goes from (0, 0) to (menuWidth, menuHeight)
    ;We will use it to keep track of where to draw button after menu is dragged around.
    field xOffset%
    field yOffset%
    field rect.Rectangle
    field r%
    field g%
    field b%

    field buttonText$
End Type    

Function CreateRect.Rectangle(x%, y%, width%, height%) 
    Local r.Rectangle = new Rectangle
    r\x = x
    r\y = y
    r\width = width
    r\height = height
    return r
End Function

Function UIDoButton%(m.PracticeMenu, buttonText$, x%, y%, width%, height%, r%=0, g%=0, b%=0)
    Local f.FlopButton = new FlopButton
    m\UIID = m\UIID + 1
    f\id = m\UIID
    f\rect = CreateRect(x, y, width, height)
    f\r = r
    f\g = g
    f\b = b
    f\buttonText = buttonText

	if ui_element_is_active(m, f\id) then		
		if MouseReleased1 and PointInRect(m\pixelX, m\pixelY, f\rect)
			m\activeUIID = 0
			MouseReleased1 = false
			debuglog("RELEASED MOUSE ON BUTTON")
			return true
		endif
	else if ui_element_is_hot(m, f\id) then
		if MouseHit1 then
			m\activeUIID = f\id
			MouseHit1 = false
			debuglog("SET BUTTON ACTIVE")
		endif
	endif

	If PointInRect(m\pixelX, m\pixelY, f\rect) then
		;DebugLog("SET BUTTON HOT")
		ui_element_set_hot(m, f\id)
	endif


	;Currently if 2 or more buttons are overlapping, when clicking on
	;a button, both or more buttons are activated instead of just 1 button.
	;if PointInRect(m\pixelX, m\pixelY, f\rect) then
	;	m\hotButton = f
	;	if MouseHit1 Then
	;		m\activeButton = f
	;		return true
	;	endif
	;endif

    ;MAKE IT SO MINIMUM BUTTON WIDTH IS NOT LOWER THAN STRING WIDTH

    return false
End Function

Function DeleteFlopButton(f.FlopButton)
	Delete(f\rect)
	Delete(f)
End Function

Function MouseInRect%(r.Rectangle)

    Local mx% = MouseX()
    local my% = MouseY()

    If mx < r\x Then Return False
    If mx > r\x + r\width Then Return False

    If my < r\y Then Return False
    If my > r\y + r\height Then Return false

    Return True
End Function

Function PointInRect%(x#, y#, r.Rectangle)
	if x < r\x Then Return False
	if x > r\x + r\width Then Return False
	if y < r\y Then Return False
	if y > r\y + r\height Then Return False
	
	Return True

End Function

Function TeleportPlayer(StrTemp$)

	Select StrTemp
		Case "895", "scp-895"
			StrTemp = "coffin"
		Case "scp-914"
			StrTemp = "914"
		Case "offices", "office"
			StrTemp = "room2offices"
	End Select
	
	For r.Rooms = Each Rooms
		If r\RoomTemplate\Name = StrTemp Then
			;PositionEntity (Collider, EntityX(r\obj), 0.7, EntityZ(r\obj))
			PositionEntity (Collider, EntityX(r\obj), EntityY(r\obj)+0.7, EntityZ(r\obj))
			ResetEntity(Collider)
			UpdateDoors()
			UpdateRooms()
			For it.Items = Each Items
				it\disttimer = 0
			Next
			PlayerRoom = r
			Exit
		EndIf
	Next
	
	If PlayerRoom\RoomTemplate\Name <> StrTemp Then CreateConsoleMsg("Room not found.",255,150,0)
	

End Function




