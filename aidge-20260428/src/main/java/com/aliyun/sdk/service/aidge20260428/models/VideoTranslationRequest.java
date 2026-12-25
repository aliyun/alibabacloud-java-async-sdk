// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aidge20260428.models;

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
 * {@link VideoTranslationRequest} extends {@link RequestModel}
 *
 * <p>VideoTranslationRequest</p>
 */
public class VideoTranslationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizCode")
    private String bizCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Capabilities")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> capabilities;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableLipSync")
    private Boolean enableLipSync;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EnableQualityCheck")
    private Boolean enableQualityCheck;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnhanceSpeechClarity")
    private Boolean enhanceSpeechClarity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EraseOnly")
    private Boolean eraseOnly;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RemoveLogo")
    private Boolean removeLogo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SourceLanguage")
    private String sourceLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubtitleMode")
    private String subtitleMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TargetLanguage")
    private String targetLanguage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VideoUrl")
    @com.aliyun.core.annotation.Validation(required = true)
    private String videoUrl;

    private VideoTranslationRequest(Builder builder) {
        super(builder);
        this.bizCode = builder.bizCode;
        this.capabilities = builder.capabilities;
        this.enableLipSync = builder.enableLipSync;
        this.enableQualityCheck = builder.enableQualityCheck;
        this.enhanceSpeechClarity = builder.enhanceSpeechClarity;
        this.eraseOnly = builder.eraseOnly;
        this.removeLogo = builder.removeLogo;
        this.sourceLanguage = builder.sourceLanguage;
        this.subtitleMode = builder.subtitleMode;
        this.targetLanguage = builder.targetLanguage;
        this.videoUrl = builder.videoUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VideoTranslationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizCode
     */
    public String getBizCode() {
        return this.bizCode;
    }

    /**
     * @return capabilities
     */
    public java.util.List<String> getCapabilities() {
        return this.capabilities;
    }

    /**
     * @return enableLipSync
     */
    public Boolean getEnableLipSync() {
        return this.enableLipSync;
    }

    /**
     * @return enableQualityCheck
     */
    public Boolean getEnableQualityCheck() {
        return this.enableQualityCheck;
    }

    /**
     * @return enhanceSpeechClarity
     */
    public Boolean getEnhanceSpeechClarity() {
        return this.enhanceSpeechClarity;
    }

    /**
     * @return eraseOnly
     */
    public Boolean getEraseOnly() {
        return this.eraseOnly;
    }

    /**
     * @return removeLogo
     */
    public Boolean getRemoveLogo() {
        return this.removeLogo;
    }

    /**
     * @return sourceLanguage
     */
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    /**
     * @return subtitleMode
     */
    public String getSubtitleMode() {
        return this.subtitleMode;
    }

    /**
     * @return targetLanguage
     */
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    /**
     * @return videoUrl
     */
    public String getVideoUrl() {
        return this.videoUrl;
    }

    public static final class Builder extends Request.Builder<VideoTranslationRequest, Builder> {
        private String bizCode; 
        private java.util.List<String> capabilities; 
        private Boolean enableLipSync; 
        private Boolean enableQualityCheck; 
        private Boolean enhanceSpeechClarity; 
        private Boolean eraseOnly; 
        private Boolean removeLogo; 
        private String sourceLanguage; 
        private String subtitleMode; 
        private String targetLanguage; 
        private String videoUrl; 

        private Builder() {
            super();
        } 

        private Builder(VideoTranslationRequest request) {
            super(request);
            this.bizCode = request.bizCode;
            this.capabilities = request.capabilities;
            this.enableLipSync = request.enableLipSync;
            this.enableQualityCheck = request.enableQualityCheck;
            this.enhanceSpeechClarity = request.enhanceSpeechClarity;
            this.eraseOnly = request.eraseOnly;
            this.removeLogo = request.removeLogo;
            this.sourceLanguage = request.sourceLanguage;
            this.subtitleMode = request.subtitleMode;
            this.targetLanguage = request.targetLanguage;
            this.videoUrl = request.videoUrl;
        } 

        /**
         * <p>The font business code.</p>
         * 
         * <strong>example:</strong>
         * <p>BizCode</p>
         */
        public Builder bizCode(String bizCode) {
            this.putQueryParameter("BizCode", bizCode);
            this.bizCode = bizCode;
            return this;
        }

        /**
         * <p>The list of translation capabilities. Valid values: speech and visual. You can select both. At least one capability must be specified. Duplicate values are not accepted.</p>
         * <p>This parameter is required.</p>
         */
        public Builder capabilities(java.util.List<String> capabilities) {
            String capabilitiesShrink = shrink(capabilities, "Capabilities", "json");
            this.putBodyParameter("Capabilities", capabilitiesShrink);
            this.capabilities = capabilities;
            return this;
        }

        /**
         * <p>Specifies whether to enable lip sync. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableLipSync(Boolean enableLipSync) {
            this.putQueryParameter("EnableLipSync", enableLipSync);
            this.enableLipSync = enableLipSync;
            return this;
        }

        /**
         * <p>Specifies whether to enable the quality check for on-screen text processing. This parameter takes effect only when the Capabilities parameter includes visual and is explicitly set to true. If only speech is selected, this parameter is ignored. The system does not perform quality checks, return quality check fields, or report errors due to this parameter. Enabling the quality check may increase the waiting time. Do not enable it unless necessary. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableQualityCheck(Boolean enableQualityCheck) {
            this.putBodyParameter("EnableQualityCheck", enableQualityCheck);
            this.enableQualityCheck = enableQualityCheck;
            return this;
        }

        /**
         * <p>Specifies whether to enable speech clarity enhancement. Default value: false. This parameter takes effect only when Capabilities includes speech.</p>
         */
        public Builder enhanceSpeechClarity(Boolean enhanceSpeechClarity) {
            this.putQueryParameter("EnhanceSpeechClarity", enhanceSpeechClarity);
            this.enhanceSpeechClarity = enhanceSpeechClarity;
            return this;
        }

        /**
         * <p>Specifies whether to only erase on-screen text without translation. This parameter is valid only when the Capabilities parameter includes visual. Valid values:</p>
         * <ul>
         * <li>true: Erases only the on-screen text without translation.</li>
         * <li>false: Translates the on-screen text.
         * Default value: false.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder eraseOnly(Boolean eraseOnly) {
            this.putQueryParameter("EraseOnly", eraseOnly);
            this.eraseOnly = eraseOnly;
            return this;
        }

        /**
         * <p>Specifies whether to erase brand logos. This parameter is valid only when the Capabilities parameter includes visual. Valid values:</p>
         * <ul>
         * <li>true: Erases brand logos.</li>
         * <li>false: Retains brand logos.
         * Default value: false. This parameter is independent of the EraseOnly parameter.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder removeLogo(Boolean removeLogo) {
            this.putQueryParameter("RemoveLogo", removeLogo);
            this.removeLogo = removeLogo;
            return this;
        }

        /**
         * <p>The language of the original video (source language). For supported languages, see Language support.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder sourceLanguage(String sourceLanguage) {
            this.putBodyParameter("SourceLanguage", sourceLanguage);
            this.sourceLanguage = sourceLanguage;
            return this;
        }

        /**
         * <p>Specifies the subtitle processing mode. This parameter is valid only when the Capabilities parameter includes speech. Valid values:</p>
         * <ul>
         * <li>erase: Erases only the original subtitles.</li>
         * <li>replace: Replaces the original subtitles with translated subtitles. The original subtitles are erased and subtitles synchronized with the translated speech are added.</li>
         * <li>If this parameter is not specified, the original subtitles are not processed. The original subtitles are not erased and no new subtitles are added.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>replace</p>
         */
        public Builder subtitleMode(String subtitleMode) {
            this.putQueryParameter("SubtitleMode", subtitleMode);
            this.subtitleMode = subtitleMode;
            return this;
        }

        /**
         * <p>Required when the Capabilities parameter includes speech. If only visual is included and EraseOnly is set to true, this parameter is optional and is ignored if provided. Required in all other cases.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder targetLanguage(String targetLanguage) {
            this.putBodyParameter("TargetLanguage", targetLanguage);
            this.targetLanguage = targetLanguage;
            return this;
        }

        /**
         * <p>The URL of the video (MP4/MOV, ≤ 200 MB).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/product-demo.mp4">https://cdn.example.com/product-demo.mp4</a></p>
         */
        public Builder videoUrl(String videoUrl) {
            this.putBodyParameter("VideoUrl", videoUrl);
            this.videoUrl = videoUrl;
            return this;
        }

        @Override
        public VideoTranslationRequest build() {
            return new VideoTranslationRequest(this);
        } 

    } 

}
