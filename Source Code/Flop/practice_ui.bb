Include "Source Code/Flop/practice.bb"
Include "Source Code/Flop/flopFunctions.bb"

Function ui_element_is_active(m.PracticeMenu, id%)
	
	if m\activeUIID = id then return true
	return false

End Function

Function ui_element_is_hot(m.PracticeMenu, id%)
	if m\hotUIIDLastFrame = id  or m\hotUIID = id then return true
	return false
end function

Function ui_element_set_hot(m.PracticeMenu, id%)
	m\hotUIID = id
end function

Function ui_do_button%(m.PracticeMenu, buttonText$, x%, y%, width%, height%, toggle%=-1, r%=0, g%=0, b%=0, tr%=255, tg%=255, tb%=255)
    Local f.FlopButton = new FlopButton
    m\UIID = m\UIID + 1
    f\id = m\UIID
    f\rect = CreateRect(x, y, width, height)
    f\r = r
    f\g = g
    f\b = b
    
    f\textR = tr
    f\textG = tg
    f\textB = tb
    
    f\buttonText = buttonText
    
    f\toggle = toggle

	if ui_element_is_active(m, f\id) then
		if MouseReleased1 and MouseInMenuRectTranslated(m, f\rect);PointInRect(m\pixelX, m\pixelY, f\rect)
			m\activeUIID = 0
			MouseReleased1 = false
			if f\toggle <> -1 then
				Debuglog("TOGGLE BEFORE: " + str(f\toggle))
				f\toggle = not f\toggle
				Debuglog("TOGGLE AFTER " + str(f\toggle))
				return f\toggle
			endif
			return true
		endif
	else if ui_element_is_hot(m, f\id) then
		if MouseHit1 then
			m\activeUIID = f\id
			MouseHit1 = false
			debuglog("SET BUTTON ACTIVE")
		endif
	endif

	If MouseInMenuRectTranslated(m, f\rect) Then ;PointInRect(m\pixelX, m\pixelY, f\rect) then
		ui_element_set_hot(m, f\id)
	endif

    ;MAKE IT SO MINIMUM BUTTON WIDTH IS NOT LOWER THAN STRING WIDTH
	if f\toggle <> -1 then
		return f\toggle
	endif
    return false
End Function

Function ui_do_text(m.PracticeMenu, s$, x%, y%, centerX%=false, centerY%=false, r%=255, g%=255, b%=255, font.FlopFont=null)

	local f.FlopText = new FlopText
	m\UIID = m\UIID + 1
	f\id = m\UIID
	
	f\s = s
	
	f\cx = centerX
	f\cy = centerY
	
	if font <> null then
		f\font = font
		AASetFont(f\font\font)
	else
		AASetFont(MenuFont\font)
	endif
	f\rect = new Rectangle
	f\rect\width = AAStringWidth(f\s)
	f\rect\height = AAStringHeight(f\s)
	
	if f\cx then
		Local halfWidth% = f\rect\width / 2
		f\rect\x = x - halfWidth
	else
		f\rect\x = x
	endif
	if f\cy then
		Local halfHeight% = f\rect\height / 2
		f\rect\y = y - halfHeight
	else
		f\rect\y = y
	endif
	
	f\r = r
	f\g = g
	f\b = b

	if ui_element_is_active(m, f\id) then		
		if MouseReleased1 and MouseInMenuRectTranslated(m, f\rect);PointInRect(m\pixelX, m\pixelY, f\rect)
			m\activeUIID = 0
			MouseReleased1 = false
			return true
		endif
	else if ui_element_is_hot(m, f\id) then
		if MouseHit1 then
			m\activeUIID = f\id
			MouseHit1 = false
			debuglog("SET BUTTON ACTIVE")
		endif
	endif

	If MouseInMenuRectTranslated(m, f\rect) Then ;PointInRect(m\pixelX, m\pixelY, f\rect) then
		;debuglog("we in this biatch")
		ui_element_set_hot(m, f\id)
	endif

End Function

Function ui_do_drawing%(m.PracticeMenu, f%(PracticeMenu), r%(PracticeMenu))
	Local fd.FlopDrawing = new FlopDrawing
	m\UIID = m\UIID + 1
	fd\id = m\UIID
	fd\updateFunc = f
	fd\renderFunc = r
	return fd\updateFunc(m)
End Function
















