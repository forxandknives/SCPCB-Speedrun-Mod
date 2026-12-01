Include "Source Code/Flop/practice.bb"

Global MenuTextureWidth%  = Int(Floor(GraphicsWidth() * 0.80));2048
Global MenuTextureHeight% = Int(Floor(GraphicsHeight() * 0.70));1024

Global FontMultiplier# = 0.03
;Its blurry mf fix it
MenuFont% = AALoadFont("GFX\font\mono\mono.ttf", int(MenuTextureHeight * FontMultiplier), 0, 0, 0)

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

	field textR%
	field textG%
	field textB%

    field buttonText$
    
    field toggle%
End Type    

Type FlopText
	field id%
	
	field s$
	
	field x%
	field y%
	
	field cx%
	field cy%
	
	field r%
	field g%
	field b%
	
	;Giving it a rect incase we want some hover events or whatever.
	field rect.Rectangle
end type

Function CreateRect.Rectangle(x%, y%, width%, height%) 
    Local r.Rectangle = new Rectangle
    r\x = x
    r\y = y
    r\width = width
    r\height = height
    return r
End Function


Function DeleteFlopButton(f.FlopButton)
	Delete(f\rect)
	Delete(f)
End Function

Function DeleteFlopText(f.FlopText)
	Delete(f\rect)
	delete(f)
end function

Function MouseInRect%(r.Rectangle)

    Local mx% = MouseX()
    local my% = MouseY()

    If mx < r\x Then Return False
    If mx > r\x + r\width Then Return False

    If my < r\y Then Return False
    If my > r\y + r\height Then Return false

    Return True
End Function

Function MouseInMenuRectTranslated%(m.PracticeMenu, r.Rectangle)
	;This function takes the position of a rectangle in the practice menu,
	;which is always from x=0->menuwidth and y=0->menuheight
	;We must translate the coordinates to the actual position on the screen.
	Local newR.Rectangle = New Rectangle
	newR\x = r\x + m\rect\x
	newR\y = r\y + m\rect\y
	newR\width = r\width
	newR\height = r\height
	Local y = MouseInRect(newR)
	Delete(newR)
	return y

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




