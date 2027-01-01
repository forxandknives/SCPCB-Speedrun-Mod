Include "Source Code/Flop/practice.bb"

Global MenuTextureWidth%  = Int(Floor(GraphicsWidth() * 0.80));2048
Global MenuTextureHeight% = Int(Floor(GraphicsHeight() * 0.70));1024

Include "Source Code/Flop/flopFonts.bb"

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
    
    field useShader%
End Type    

Function CreateRect.Rectangle(x%, y%, width%, height%) 
    Local r.Rectangle = new Rectangle
    r\x = x
    r\y = y
    r\width = width
    r\height = height
    return r
End Function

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
	
	field font.FlopFont
	
	;Giving it a rect incase we want some hover events or whatever.
	field rect.Rectangle
end type

Type FlopDrawing
	field id%
	field updateFunc%(PracticeMenu)
	field renderFunc%(PracticeMenu)
End Type

Type FlopTick
	field id%
	
	field s$
	field font.FlopFont
	field r%
	field g%
	field b%
	
	;Main rectangle
	field rect.Rectangle	
	field tickRect.Rectangle
	field innerTickRect.Rectangle
	
	field value%
End Type

Type FlopFunction
	field void%()
end type

Function DeleteFlopButton(f.FlopButton)
	Delete(f\rect)
	Delete(f)
End Function

Function DeleteFlopText(f.FlopText)
	Delete(f\rect)
	delete(f)
end function

Function DeleteFlopDrawing(fd.FlopDrawing)
	delete(fd)
End Function

Function DeleteFlopTick(t.FlopTick)
	Delete(t\rect)
	Delete(t\tickRect)
	Delete(t\innerTickRect)
	Delete(t)
End Function

Function DeleteFlopFunctions()
	for f.FlopFunction = each FlopFunction
		delete(f)
	next
end function

Function CheckForMemoryLeaksPracticeMenu$()
	
	;Practice Menu (should just be a singleton but just in case.)
	Local s$ = ""
	Local counter% = 0
	Local m.PracticeMenu
	Local r.Rectangle
	Local t.FlopText
	Local d.FlopDrawing
	Local tick.FlopTick
	
	for m.PracticeMenu = each PracticeMenu
		if m <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: PracticeMenu. Count: " + str(counter) + " | "
		endif
	next
	
	;Rectangles
	counter = 0
	for r.Rectangle = each Rectangle
		if r <> null then
			counter = counter + 1
			s = s +"MEMORY LEAK: (Rectangle) Count: " + str(counter) + " | "
		endif
	next
	
	;Buttons
	counter = 0
	For b.FlopButton = each FlopButton
		if b <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopButton) Count: " + str(counter) + " | "
		endif
	next
	
	;Text
	counter = 0
	for t.FlopText = each FlopText
		if t <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopText) Count: " + str(counter) + " | "
		endif
	next
	
	;Drawing
	counter = 0
	for d.FlopDrawing = each FlopDrawing
		if d <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopDrawing) Count: " + str(counter) + " | "
		endif
	next
	
	;Font
	counter = 0
	For f.FlopFont = each FlopFont
		if f <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopFont) Count: " + str(counter) + " | "
		endif
	next
	
	;Shaders
	counter = 0
	For shader.FlopShader = each FlopShader
		if shader <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopShader " + shader\file$ + ") Count: " + str(counter) + " | "
		endif
	next
	
	;Ticks
	counter = 0
	For tick.FlopTick = Each FlopTick
		if t <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopTick Text: " + tick\s + ") Count: " + str(counter) + " | "
		endif
	next
	
	;Commands
	counter = 0
	For command.FlopCommand = each FlopCommand
		if command <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopCommand Command: " + command\command + ") Count: " + str(counter) + " | "
		endif
	next
	
	;Console
	counter = 0
	For console.FlopConsole = each FlopConsole
		if console <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopConsole)" + " Count: " + str(counter) + " | "
		endif
	next
	
	;Console Functions
	counter = 0
	For cf.ConsoleFunction = each ConsoleFunction
		if cf <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (Console Function)" + " Count: " + str(counter) + " | "
		endif
	next
	
	;Strings from SplitString()
	counter = 0
	For splits.Split = each Split
		if splits <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (Split: " + splits\arr[0] + ")" + " Count: " + str(counter) + " | "
		endif
	next	
	
	;Flop Function
	counter = 0
	For ff.FlopFunction = each FlopFunction
		if ff <> null then
			counter = counter + 1
			s = s + "MEMORY LEAK: (FlopFunction) Count: " + str(counter) + " | "
		endif
	next	
	return s
End Function

Function MouseInRect%(r.Rectangle)

    Local mx% = MouseX()
    Local my% = MouseY()

	local x% = r\x + 1
	local y% = r\y + 1
	local w% = r\width - 2
	local h% = r\height - 2

	Local ret = (mx >= x And mx < x + w And my >= y and my < y + h)
	
    ;If mx < r2\x Then Return False
    ;If mx > r2\x + r2\width Then Return False
;
    ;If my < r2\y Then Return False
    ;If my > r2\y + r2\height Then Return false

    Return ret
End Function

Function MouseInMenuTranslated%(m.PracticeMenu, x%, y%, width%, height%)
	Local t.Rectangle = new Rectangle
	t\x = x + m\rect\x
	t\y = y + m\rect\y
	t\width = width
	t\height = height
	Local ret% = MouseInRect(t)
	Delete(t)
	return ret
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

Function TeleportPlayer(room.Rooms)

	Select StrTemp
		Case "895", "scp-895"
			StrTemp = "coffin"
		Case "scp-914"
			StrTemp = "914"
		Case "offices", "office"
			StrTemp = "room2offices"
	End Select
	
	For r.Rooms = Each Rooms
		If r\x = room\x and r\z = room\z Then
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

Function Round%(x#)
	Local d# = x - Floor(x)
	
	if d >= 0.5 then
		Return int(ceil(x))
	else
		return int(floor(x))
	endif
end function




