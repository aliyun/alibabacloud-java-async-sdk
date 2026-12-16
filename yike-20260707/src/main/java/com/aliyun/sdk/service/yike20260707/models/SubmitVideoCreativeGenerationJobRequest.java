// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link SubmitVideoCreativeGenerationJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitVideoCreativeGenerationJobRequest</p>
 */
public class SubmitVideoCreativeGenerationJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AspectRatio")
    @com.aliyun.core.annotation.Validation(required = true)
    private String aspectRatio;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AvatarData")
    private String avatarData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobParams")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutputLanguages")
    private String outputLanguages;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resolution")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resolution;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SceneType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sceneType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserMaterials")
    private String userMaterials;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WithSubtitles")
    private Boolean withSubtitles;

    private SubmitVideoCreativeGenerationJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.aspectRatio = builder.aspectRatio;
        this.avatarData = builder.avatarData;
        this.jobParams = builder.jobParams;
        this.outputLanguages = builder.outputLanguages;
        this.resolution = builder.resolution;
        this.sceneType = builder.sceneType;
        this.userData = builder.userData;
        this.userMaterials = builder.userMaterials;
        this.withSubtitles = builder.withSubtitles;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitVideoCreativeGenerationJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return aspectRatio
     */
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    /**
     * @return avatarData
     */
    public String getAvatarData() {
        return this.avatarData;
    }

    /**
     * @return jobParams
     */
    public String getJobParams() {
        return this.jobParams;
    }

    /**
     * @return outputLanguages
     */
    public String getOutputLanguages() {
        return this.outputLanguages;
    }

    /**
     * @return resolution
     */
    public String getResolution() {
        return this.resolution;
    }

    /**
     * @return sceneType
     */
    public String getSceneType() {
        return this.sceneType;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    /**
     * @return userMaterials
     */
    public String getUserMaterials() {
        return this.userMaterials;
    }

    /**
     * @return withSubtitles
     */
    public Boolean getWithSubtitles() {
        return this.withSubtitles;
    }

    public static final class Builder extends Request.Builder<SubmitVideoCreativeGenerationJobRequest, Builder> {
        private String regionId; 
        private String aspectRatio; 
        private String avatarData; 
        private String jobParams; 
        private String outputLanguages; 
        private String resolution; 
        private String sceneType; 
        private String userData; 
        private String userMaterials; 
        private Boolean withSubtitles; 

        private Builder() {
            super();
        } 

        private Builder(SubmitVideoCreativeGenerationJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.aspectRatio = request.aspectRatio;
            this.avatarData = request.avatarData;
            this.jobParams = request.jobParams;
            this.outputLanguages = request.outputLanguages;
            this.resolution = request.resolution;
            this.sceneType = request.sceneType;
            this.userData = request.userData;
            this.userMaterials = request.userMaterials;
            this.withSubtitles = request.withSubtitles;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The aspect ratio. Valid values: 16:9 (default), 9:16, 4:3, and 3:4.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>4:3</p>
         */
        public Builder aspectRatio(String aspectRatio) {
            this.putQueryParameter("AspectRatio", aspectRatio);
            this.aspectRatio = aspectRatio;
            return this;
        }

        /**
         * <p>The digital human information. It is a JSON string and is required for the creator-talk, creator-sales, and avatar-broadcast scenes. It contains the following fields:</p>
         * <ul>
         * <li>AvatarPortrait: the digital human portrait. Required. String. The media asset ID of the portrait image or the image URL.</li>
         * <li>AvatarVoice: the digital human voice. Optional. String. The audio ID of the human voice or the audio URL.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AvatarPortrait&quot;:&quot;xxxxxxx&quot;,&quot;AvatarVoice&quot;:&quot;<a href="https://ice-ai-saas.oss-cn-shanghai.aliyuncs.com/ice-ai-saas-prd/xxxxxxx%5C%22%7D">https://ice-ai-saas.oss-cn-shanghai.aliyuncs.com/ice-ai-saas-prd/xxxxxxx\&quot;}</a></p>
         */
        public Builder avatarData(String avatarData) {
            this.putQueryParameter("AvatarData", avatarData);
            this.avatarData = avatarData;
            return this;
        }

        /**
         * <p>The job parameters. It is a JSON string and contains the following fields:</p>
         * <ul>
         * <li>TextType: Integer. Required. The text type. Valid values: 1 (original draft, such as product or news information, which the system automatically converts into a voiceover script) and 2 (voiceover script).</li>
         * <li>TextContent: String. Required. The text content. Maximum length: 10,000 characters.</li>
         * <li>VoiceDuration: Integer. Optional. The expected voiceover duration. Set this field when TextType is 1. Unit: seconds. Default value: 60. The final video will be slightly shorter than the expected duration.</li>
         * <li>NarrationVoiceId: String. The narration voice ID. Only valid for briefing-voiceover.</li>
         * <li>SceneImage: Object. Optional. The scene image. Only the three creator marketing scenes (creator-sales, creator-talk, and product-showcase) can carry effective fields. If effective fields are passed in other scenes, an InvalidParameter error is returned. If both fields are empty (including not passed or an empty object {}), it is equivalent to not being provided, and the behavior is consistent with the existing pipeline without rejecting the job. Prompt and BackgroundMediaId or BackgroundMediaUrl are both optional, can coexist, and are not mutually exclusive. If only Prompt is passed, the text mode is used to generate a scene image. If only the background image is passed, the background image mode is used to fuse based on the background image. If both are passed, the background image prevails. If both BackgroundMediaId and BackgroundMediaUrl are passed, BackgroundMediaUrl takes precedence. It contains the following sub-fields:<ul>
         * <li>Prompt: String. Optional. The text description of the scene image. Maximum length: 2,000 characters. If the length exceeds the limit, an InvalidParameter error is returned. A blank string is considered as not provided.</li>
         * <li>BackgroundMediaId: String. Optional. The media asset ID of the background image. It is parsed into a URL by ice-media during submission. If the parsing fails, the job is rejected immediately.</li>
         * <li>BackgroundMediaUrl: String. Optional. The direct URL of the background image. It must be an HTTP or HTTPS URL. In this case, media asset parsing is not performed.</li>
         * </ul>
         * </li>
         * <li>Watermark: Boolean. Optional. Specifies whether to enable the AI watermark. Valid values: true and false.</li>
         * <li>SubtitleLayout: String. Optional. The subtitle layout strategy. Valid values: single-line (single line first) and auto-wrap (automatic line wrapping). Default value: auto-wrap. This field takes effect only when WithSubtitles is set to true.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;TextType&quot;:2,&quot;TextContent&quot;:&quot;Today, Beijing held a press conference to announce plans to further optimize the city&quot;s transportation network, including adding three new subway lines within the next three years....&quot;,&quot;SceneImage&quot;:{&quot;Prompt&quot;:&quot;Real scene of a modern minimalist home kitchen, built-in steam oven and under-counter water purifier, warm white soft lighting, light gray marble countertop with white cabinets, clean and transparent image with a real-life atmosphere, vertical screen composition&quot;,&quot;BackgroundMediaId&quot;:&quot;<Media asset ID>&quot;,&quot;BackgroundMediaUrl&quot;:&quot;<a href="https://example.com/bg.jpg%22%7D%7D">https://example.com/bg.jpg&quot;}}</a></p>
         */
        public Builder jobParams(String jobParams) {
            this.putQueryParameter("JobParams", jobParams);
            this.jobParams = jobParams;
            return this;
        }

        /**
         * <p>The output language. It is a JSON array string. Valid values: CN, EN, and YUE. avatar-broadcast and creator-sales only support Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;CN&quot;,&quot;EN&quot;,&quot;YUE&quot;]</p>
         */
        public Builder outputLanguages(String outputLanguages) {
            this.putQueryParameter("OutputLanguages", outputLanguages);
            this.outputLanguages = outputLanguages;
            return this;
        }

        /**
         * <p>The resolution. Valid values:</p>
         * <ul>
         * <li>1080P</li>
         * <li>720P (default)</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>720P</p>
         */
        public Builder resolution(String resolution) {
            this.putQueryParameter("Resolution", resolution);
            this.resolution = resolution;
            return this;
        }

        /**
         * <p>The scene type. Valid values:</p>
         * <ul>
         * <li>briefing-voiceover: News broadcast (supplements voiceover with B-roll footage or without a digital human).</li>
         * <li>creator-talk: Creator explanation (multi-shot, news, science, or finance).</li>
         * <li>creator-sales: Creator sales (three-part structure, sales, review, or store visit).</li>
         * <li>avatar-broadcast: Digital human broadcast (fixed single shot, broadcast, announcement, or template).</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>creator-sales</p>
         */
        public Builder sceneType(String sceneType) {
            this.putQueryParameter("SceneType", sceneType);
            this.sceneType = sceneType;
            return this;
        }

        /**
         * <p>The custom parameters. It is a JSON string and is returned as-is in query or callback results. Maximum length: 8,192 characters. System reserved words:</p>
         * <ul>
         * <li>NotifyAddress: the callback URL (must start with http(s)://, maximum length: 2,048 characters). The callback is triggered after the node reaches the desired state.</li>
         * <li>UserId: the UID of the actual resource ownership. If missing, it falls back to CallerUid.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>12374214127312673137132</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        /**
         * <p>The list of user materials. It is a JSON array string and contains the following fields:</p>
         * <ul>
         * <li>MediaId: the media asset ID (images or videos uploaded to Wanjing Yike).</li>
         * <li>Type: the media type.</li>
         * <li>Action: the material usage method. Valid values: match (matches suitable clips from the video material based on the voiceover) and insert (inserts the video material before the CTA shot, which is intelligently analyzed after generating shots based on the voiceover, and is only valid for videos). Default value: match.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Type&quot;:&quot;video&quot;,&quot;MediaId&quot;:&quot;xxxxxxxx&quot;,&quot;Action&quot;:&quot;match&quot;}]</p>
         */
        public Builder userMaterials(String userMaterials) {
            this.putQueryParameter("UserMaterials", userMaterials);
            this.userMaterials = userMaterials;
            return this;
        }

        /**
         * <p>Specifies whether to include subtitles. Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder withSubtitles(Boolean withSubtitles) {
            this.putQueryParameter("WithSubtitles", withSubtitles);
            this.withSubtitles = withSubtitles;
            return this;
        }

        @Override
        public SubmitVideoCreativeGenerationJobRequest build() {
            return new SubmitVideoCreativeGenerationJobRequest(this);
        } 

    } 

}
