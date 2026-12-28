#version 150
/*
 * Research shader asset only. Version 0.1.0 does NOT load this shader.
 * Temporal accumulation is disabled until valid motion vectors are available.
 */
uniform sampler2D DiffuseSampler;
uniform sampler2D HistorySampler;
uniform sampler2D DepthSampler;
uniform vec2 InputSize;
uniform vec2 OutputSize;
uniform float HistoryWeight;
uniform float Sharpness;
in vec2 texCoord;
out vec4 fragColor;
void main() {
 vec2 uv = gl_FragCoord.xy / OutputSize;
 vec2 px = 1.0 / InputSize;
 vec3 a = texture(DiffuseSampler, uv + px * vec2(-0.5, -0.5)).rgb;
 vec3 b = texture(DiffuseSampler, uv + px * vec2( 0.5, -0.5)).rgb;
 vec3 c = texture(DiffuseSampler, uv + px * vec2(-0.5,  0.5)).rgb;
 vec3 d = texture(DiffuseSampler, uv + px * vec2( 0.5,  0.5)).rgb;
 fragColor = vec4((a + b + c + d) * 0.25, 1.0);
}
