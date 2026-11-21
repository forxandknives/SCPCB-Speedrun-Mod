Global ShaderFolderPath$ = "Shaders/"

Global ShaderFolderEditTime% = FileTime(ShaderFolderPath)

Type FlopShader
	field file
	field shader
End Type

Function CreateFlopShader.FlopShader(file$)

	Local shader.FlopShader = new FlopShader
	shader\file = file
	shader\shader = LoadEffect(ShaderFolderPath + file)
	
	Local shaderError% = GetEffectError()
	if (shader\shader = 0 or shaderError <> 0)
		DebugLog("SHADER: " + ShaderFolderPath + shader\file + " FAILED TO LOAD. (" + shaderError + ")")
		delete(shader)
		return
	endif
	
	return shader

End Function

Function DeleteFlopShader(shader.FlopShader)
	FreeEffect(shader\shader)
	Delete(shader)
End Function

Function DeleteAllFlopShaders()
	for s.FlopShader = each FlopShader
		debuglog("DELETING: " + s\file)
		DeleteFlopShader(s)
	next
End Function