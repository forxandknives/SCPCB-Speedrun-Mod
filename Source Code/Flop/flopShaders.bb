Include "Source Code/Flop/flopFunctions.bb"
Include "Source Code/Flop/practice_menu_console.bb"

Global ShaderFolderPath$ = "Shaders/"

Global ShaderFolderEditTime% = FileTime(ShaderFolderPath)

Type FlopShader
	field file$
	field shader
End Type

Global shader.FlopShader
Global shader2.FlopShader
Global buttonShader.FlopShader

;TEMPORARY REMOVE
Global ButtonImage% = 0

Function CreateFlopShader.FlopShader(m.PracticeMenu, file$)

	Local s.FlopShader = new FlopShader
	s\file = file
	s\shader = LoadEffect(ShaderFolderPath + file)
	
	Local out$ = ""
	Local problem% = CONSOLE_DEFAULT
	Local shaderError$ = GetEffectError()
	if (s\shader = 0 or shaderError <> "")
		;FlopConsoleAlert(m, shaderError, CONSOLE_ERROR)
		;DebugLog("SHADER: " + ShaderFolderPath + s\file + " FAILED TO LOAD. (" + shaderError + ")")
		out = shaderError
		problem = CONSOLE_ERROR
	endif
	if out = "" then
		out = "Shader " + s\file + " loaded successfully."
		problem = CONSOLE_OK
	endif
	if m\console <> null then
		FlopConsoleAlert(m, out, problem)
	else
		CreateConsoleMsg(out)
	endif
	return s

End Function

;We really should do some error checking here.
Function CreateAllFlopShaders(m.PracticeMenu)
	shader = CreateFlopShader(m, "shader.fx")
	shader2 = CreateFlopShader(m, "map_display_shader.fx")
	SetEffectVector(shader2\shader, "gTexSize", MenuTextureWidth, MenuTextureHeight, -1, -1)
	buttonShader = CreateFlopShader(m, "selected_button.fx")
end function

;HAVE THIS CALL CREATEALLFLOPSHADERS INSTEAD OF WHATEVER THIS IS
Function ReloadFlopShader.FlopShader(m.PracticeMenu, s.FlopShader)
	if s <> null then
		FreeEffect(s\shader)
		s\shader = 0
		s\shader = LoadEffect(ShaderFolderPath + s\file)
		Local shaderError$ = GetEffectError()		
		Local out$ = ""
		Local problem% = CONSOLE_DEFAULT
		if s\shader = 0 or shaderError <> "" then
			;FlopConsoleAlert(m, shaderError, CONSOLE_ERROR)
			;DebugLog("SHADER RELOAD: " + ShaderFolderPath + s\file + " FAILED TO RELOAD. (" + shaderError + ")")			
			out = shaderError
			problem = CONSOLE_ERROR
		endif
		if out = "" then
			out = "Shader " + s\file + " re-loaded successfully."
			problem = CONSOLE_OK
		endif
		if m\console <> null then
			FlopConsoleAlert(m, out, problem)
		else
			CreateConsoleMsg(out)
		endif
	endif
	return s
End Function

Function ReloadAllFlopShaders(m.PracticeMenu)
	for s.FlopShader = each FlopShader
		ReloadFlopShader(m, s)
	next
End Function

Function DeleteFlopShader(s.FlopShader)
	FreeEffect(s\shader)
	Delete(s)
End Function

Function DeleteAllFlopShaders()
	for s.FlopShader = each FlopShader
		DeleteFlopShader(s)
	next
	FreeImage(ButtonImage)
End Function