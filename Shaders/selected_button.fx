float  gTime       = 0.0;
float  gHover      = 0.0; // 0.0 or 1.0
float  gActive     = 0.0; // 1.0 if this screen is currently shown
float  gPulseSpeed = 3.0;
float  gPeakScale  = 0.85; // keeps the crest from clipping/flattening
float3 gGlowColor  = float3(0.20, 0.78, 0.0); // set B = 0.0 for pure green

struct PS_IN
{
    float2 uv : TEXCOORD0;
};

float4 ps_main(PS_IN IN) : COLOR0
{
    // Base sine wave in [0, 1], then shaped to reduce peak dwell & gamma blow-out
    float rawWave = 0.5 + 0.5 * sin(gTime * gPulseSpeed);
    float shaped  = pow(saturate(rawWave), 2.2) * gPeakScale;

    // Active tab pulses black -> glow color; hovered tab holds a steady half-glow
    float activeGlow = gActive * shaped;
    float hoverGlow  = gHover * 0.5;
    float strength   = saturate(max(activeGlow, hoverGlow));

    float3 output = lerp(float3(0.0, 0.0, 0.0), gGlowColor, strength);
    return float4(output, 0.3);
}

technique PracticeButtonGlow
{
    pass P0
    {
        AlphaBlendEnable = True;
        ZEnable          = FALSE;
        CullMode         = NONE;
        PixelShader      = compile ps_2_0 ps_main();
    }
}