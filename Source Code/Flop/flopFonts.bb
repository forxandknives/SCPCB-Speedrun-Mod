Include "Source Code/Flop/flopFunctions.bb"

Type FlopFont
	field font
	field path$
	field size%
	field bold%
	field italicize%
	field underline%
End Type

Function FlopFont.FlopFont(path$, size%, bold%=false, underline%=false, italicize%=false)
	Local f.FlopFont = New FlopFont
	f\path = path
	f\size = size
	f\bold = bold
	f\italicize = italicize
	f\underline = underline
	
	f\font = AALoadFont(path, size, bold, italicize, underline)
	
	return f
End Function

Function ReloadFlopFont(f.FlopFont, size%=0)
	if f\font <> 0
		FreeFont(f\font)
		if size <> 0 then
			f\size = size
		endif
		f\font = AALoadFont(f\path, f\size, f\bold, f\italicize, f\underline)
	endif
End Function

Function ReloadFlopFonts()
	for f.FlopFont = each FlopFont
		ReloadFlopFont(f)
	next
End Function

Function DeleteFlopFont(f.FlopFont)
	FreeFont(f\font)
	delete(f)
End Function

Function DeleteAllFlopFonts()
	For f.FlopFont = each FlopFont
		DeleteFlopFont(f)
	next
end Function

Global FlopFontMultiplier# = 0.03

;Global MenuFont% = AALoadFont("GFX\font\mono\mono.ttf", int(MenuTextureHeight * FontMultiplier), 0, 0, 0)
Global MenuFont.FlopFont
Global MenuHeaderFont.FlopFont

;Again with the error checking.
Function CreateAllFlopFonts()
	MenuFont.FlopFont = FlopFont("GFX\font\mono\mono.ttf", int(MenuTextureHeight * FlopFontMultiplier))
	MenuHeaderFont.FlopFont = FlopFont("GFX\font\mono\mono.ttf", int(MenuTextureHeight * 0.05))
end function











