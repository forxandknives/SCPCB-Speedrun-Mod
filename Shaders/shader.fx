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

float4 MainPS_NEW(PS_INPUT input) : COLOR0
{
	//A random shader i stole off of shadertoy. https://www.shadertoy.com/view/ctcSRj
	float time = Time % 22.5;
	if (time < 4.55) {
		return float4(input.UV.x * time, input.UV.y * time, 0.0f, 1.0f);
	} else {
		if (time < 10.50) {
			time = time - 4.55;
			return float4(input.UV.x * 4.55f, input.UV.y * 5.0f - time, 0.0f, 1.0f);
		} else {
			time = time - 10.50;
			return float4((input.UV.x * 4.55f) * 2.5f - time, input.UV.y * -2.0f, 0.0f, 1.0f);
		}
	}
}

float4 MainPS(PS_INPUT input) : COLOR0
{
	//MANGOOOOOOOOOOOOOOOOOOOOOO
	//if (input.UV.x < 0.5) return float4(1.0f, 0.0f, 0.0f, 1.0);
	//else return float4(0.0f, 1.0f, 0.0f, 1.0f);
	
	float4 tc = tex2D(RectSampler, input.UV);
	
	float4 mango = float4(input.UV.x, input.UV.y, 0.0f, 1.0f);
	
	float3 finalColor = tc.rgb + mango.rgb;
	
	return float4(finalColor, 1.0f);
	
	if (any(tc.rgb != float3(1.0f, 1.0f, 1.0f))) {
		finalColor = float3(1.0f, 0.0f, 0.0f);
	}
	if (input.UV.x <= 0.5) {
		return float4(finalColor.r, ((sin(Time/2)+1)*0.5f), finalColor.b, 1.0f);
	} else {
		return float4(finalColor.r*sin(4 * Time), finalColor.g, ((sin(Time/2)+1)*0.5f), 1.0f);
	}	
	//return float4(0.2f, 1.0f, 0.7f, 1.0f);
}

float4 SimpleAnimated(PS_INPUT input) : COLOR0 {
	float4 tc = tex2D(tex0Sampler, input.UV);
	
	if (all(tc.rgb <= 0.01)) {
		return float4(tc.rgb, 0.0);
	}
	
	float wave = 0.5 + 0.5 * sin(Time * 2.0 + input.UV.x * 6.0 + input.UV.y * 4.0);

	float3 c1 = float3(0.4, 0.0, 0.1);
	float3 c2 = float3(0.9, 0.8, 0.9);
	float3 col = lerp(c1, c2, wave);

	return float4(tc.rgb * col, tc.a);
}

technique UVColorPSOnly
{
	pass P0
	{
		AlphaBlendEnable = True;
		VertexShader = NULL;
		PixelShader = compile ps_2_0 SimpleAnimated();
	}
}