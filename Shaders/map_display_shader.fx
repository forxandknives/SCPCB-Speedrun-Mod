//For textures
texture myRect;
sampler2D RectSampler = sampler_state
{
    Texture   = <myRect>;
    MinFilter = Point;
    MagFilter = Point;
    MipFilter = None;
    AddressU  = Clamp;
    AddressV  = Clamp;
};

//For images
texture tex0;
sampler2D tex0Sampler : register(s0) = sampler_state
{
	Texture   = <tex0>;
	MinFilter = Point;
    MagFilter = Point;
    MipFilter = None;
    AddressU  = Clamp;
    AddressV  = Clamp;
};

float Time = 0.0f;

struct PS_INPUT 
{
	float2 UV : TEXCOORD0;
};

float4 JustReturn(PS_INPUT input) : COLOR0 {
	//return float4(1.0, 1.0, 1.0, 1.0);
	//float4 tc = tex2D(RectSampler, input.UV);
	float4 tc = tex2D(tex0Sampler, input.UV);
	tc.g = saturate(tc.g + 0.5f);
	return tc;
}

float4 SimpleAnimated(PS_INPUT input) : COLOR0 {
	float4 tc = tex2D(tex0Sampler, input.UV);
	
	float wave = 0.5 + 0.5 * sin(Time * 2.0 + input.UV.x * 6.0 + input.UV.y * 4.0);
	
	float3 c1 = float3(0.9, 0.2, 0.9);
	float3 c2 = float3(0.1, 0.2, 0.5);
	float3 col = lerp(c1, c2, wave);
	return float4(tc.rgb * col, tc.a);
}


//float3 gGlowColor = float3(0.6, 0.2, 0.9);
float3 gGlowColor = float3(0.0, 1.0, 0.0);
float gGlowWidth = 0.08;

float CellX = 0.0;
float CellY = 0.0;
float CellSize = 0.0;

//This is a float4 becuase we can't set float2's in blitz.
//float2 gTexSize = float2(floor(1920.0 * 0.80), floor(1080.0 * 0.70));
float4 gTexSize = float4(0.0, 0.0, 0.0, 0.0);

float4 ps_main(float2 uv : TEXCOORD0) : COLOR0
{
    float2 safeUv  = saturate(uv);
    float4 baseCol = tex2D(tex0Sampler, safeUv);

    float4 square = float4(CellX / gTexSize.x, CellY / gTexSize.y, CellSize / gTexSize.x, CellSize / gTexSize.y);

    // Derive [minU, minV] and [maxU, maxV] from `square` (xy = origin, zw = size)
    float2 sqMinUv = square.xy;
    float2 sqMaxUv = square.xy + square.zw;

    // 1.0 inside the square, 0.0 outside the square
    float insideX = step(sqMinUv.x, safeUv.x) * step(safeUv.x, sqMaxUv.x);
    float insideY = step(sqMinUv.y, safeUv.y) * step(safeUv.y, sqMaxUv.y);
    float insideMask = insideX * insideY;

    float pulse = 0.25 + (0.5 * sin(Time*5));
	//float insidePulse = saturate(pulse);
	
	float3 outRgb = lerp(float3(0.0, 0.0, 0.0), gGlowColor, pulse);
	float outAlpha = lerp(baseCol.a, 1.0, insideMask);
	
	return float4(outRgb, outAlpha);
}

technique UVColorPSOnly
{
	pass P0
	{
		AlphaBlendEnable = False;
		SrcBlend = SrcAlpha;
		DestBlend = InvSrcAlpha;
		VertexShader = NULL;
		PixelShader = compile ps_2_0 ps_main();
	}
}