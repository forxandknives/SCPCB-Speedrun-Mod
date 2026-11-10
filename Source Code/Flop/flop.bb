
Const SEED_IS_GOOD%     = 0
Const NO_SEED_PROVIDED  = 1
Const SEED_NOT_NUMBER   = 2

Const SEED_NOT_BEATABLE = 3
Const SEED_IS_BEATABLE  = 4

Const SEED_NOT_99       = 5
Const SEED_CAN_BE_99    = 6

Const SEED_NOT_100      = 7
Const SEED_CAN_BE_100   = 8

Const INVALID_SEED      = 9

Const NO_CHECK_SPECIFIED = 10
Const INVALID_CHECK      = 11

Const CHECK_FOR_BEATABLE = 12
Const CHECK_FOR_99       = 13
Const CHECK_FOR_100      = 14

Const DO_NOT_REROLL      = 15

; A small note about the CPUGenerator Function
; Make sure the CPUSeedGenerator.exe program is in the same folder as the speedrun mode .exe.
;
;	If using for your own project, first give credit :), then import flop.decls and flop.dll.
;
; Usage:
;	CPUGenerator(seed (direct only), check to perform)
;
; If using on vanilla seed, Input seed as GenerateSeedNumber(seed)
; Return value will be either SEED_IS_BEATABLE (4), SEED_CAN_BE_99 (6), or SEED_CAN_BE_100 (8)

Function FlopFunction()

	Local cpuReturn% = CPUGenerator(Abs(MilliSecs()), CHECK_FOR_BEATABLE);2536653)
	;Fprint("CPU: " + Str(cpuReturn))


End Function

Global UseFlopConsole = False

Type SplitStrings
	
	Field s$

End Type

Function Split(s$, delimiter$)

	Local length% = Len(s)
	
	If s = 0 Then Return
	
	;For i = 1 To length
	
	

End Function

Function CreateRectangleMesh(width#, height#)

	Local mesh = CreateMesh()
	Local surf = CreateSurface(mesh)
	
	Local hw# = width/2.0
	Local hh# = height/2.0
	
	Local v0 = AddVertex(surf, -hw,  hh, 0, 0.0, 0.0) ;Top Left
	Local v1 = AddVertex(surf,  hw,  hh, 0, 1.0, 0.0) ;Top Right
	Local v2 = AddVertex(surf,  hw, -hh, 0, 1.0, 1.0) ;Bottom Right
	Local v3 = AddVertex(surf, -hw, -hh, 0, 0.0, 1.0) ;Bottom Left
	
	AddTriangle(surf, v0, v1, v2)
	AddTriangle(surf, v0, v2, v3)
	
	UpdateNormals(mesh)
	
	Return mesh

End Function




