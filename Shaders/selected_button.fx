float  gTime;       // elapsed seconds

struct PS_INPUT
{
    float2 uv    : TEXCOORD0;
};

float4 main(PS_INPUT input) : COLOR
{
    float wave = 0.5 + 0.5 * sin(gTime * 2.0 + input.uv.x * 6.0 + input.uv.y * 4.0);

	float3 c1 = float3(0.4, 0.2, 0.5);
	float3 c2 = float3(0.1, 0.3, 0.9);
	float3 col = lerp(c1, c2, wave);

	return float4(col, 1.0);
}

technique UVColorPSOnly
{
	pass P0
	{
		AlphaBlendEnable = True;
		VertexShader = NULL;
		PixelShader = compile ps_2_0 main();
	}
}