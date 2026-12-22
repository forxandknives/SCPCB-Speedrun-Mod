Const SplitStringMaxAmount = 100

Type Split

	Field length%
	Field arr$[SplitStringMaxAmount] ;100 just to be safe

End Type

Function SplitString.Split(s$, delimiter$)

	Local splitArray.Split = New Split

	s = Trim(s)

	Local id% = MilliSecs()

	Local length% = Len(s)
	;Print("Length is " + Str(length))
	
	If length = 0 Then Return splitArray
	If delimiter = ""  Or Len(Delimiter) > 1 Return splitArray
			
	
	Local startIndex = -1
	Local endIndex%  = -1
	
	Local amount% = 0	
	
	For i = 1 To length	
	
		;Print(Mid(s, i, 1))
		If Mid(s, i, 1) <> delimiter Then
		
			If startIndex = -1
				startIndex = i
			EndIf
		
		EndIf
			
		If Mid(s, i, 1) = delimiter Then
			If endIndex = -1  And startIndex <> -1 Then
				endIndex = i-1
			EndIf						
		EndIf
		
		If endIndex = -1 And i = length
			endIndex = i
		EndIf
		
		If startIndex <> -1 And endIndex <> -1 Then
			;Print(s + " " + Str(startIndex) + " " + Str(endIndex))
			Local charsToRead = (endIndex - startIndex) + 1
			
			Local sub$ = Mid(s, startIndex, charsToRead)
			
			splitArray\arr[amount] = sub
			
			amount = amount + 1						
			
			If amount = 99 Then Exit
						
			startIndex = -1
			endIndex = -1	
			
		EndIf
	Next
		
	splitArray\length = amount
		
	Return splitArray
	
End Function

Function DeleteSplitString(s.Split)
	Delete(s)
end Function

Function DeleteAllSplitStrings()
	for s.Split = each Split
		delete(s)
	next
end function