// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link UpdateAppTranslateConfigRequest} extends {@link RequestModel}
 *
 * <p>UpdateAppTranslateConfigRequest</p>
 */
public class UpdateAppTranslateConfigRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisplayMode")
    private String displayMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Enabled")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean enabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SkipBotTranslate")
    private Boolean skipBotTranslate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceLanguage")
    private String sourceLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetLanguages")
    private java.util.List<String> targetLanguages;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetSelector")
    private String targetSelector;

    private UpdateAppTranslateConfigRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.displayMode = builder.displayMode;
        this.enabled = builder.enabled;
        this.skipBotTranslate = builder.skipBotTranslate;
        this.sourceLanguage = builder.sourceLanguage;
        this.targetLanguages = builder.targetLanguages;
        this.targetSelector = builder.targetSelector;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAppTranslateConfigRequest create() {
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
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return displayMode
     */
    public String getDisplayMode() {
        return this.displayMode;
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return skipBotTranslate
     */
    public Boolean getSkipBotTranslate() {
        return this.skipBotTranslate;
    }

    /**
     * @return sourceLanguage
     */
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    /**
     * @return targetLanguages
     */
    public java.util.List<String> getTargetLanguages() {
        return this.targetLanguages;
    }

    /**
     * @return targetSelector
     */
    public String getTargetSelector() {
        return this.targetSelector;
    }

    public static final class Builder extends Request.Builder<UpdateAppTranslateConfigRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private String displayMode; 
        private Boolean enabled; 
        private Boolean skipBotTranslate; 
        private String sourceLanguage; 
        private java.util.List<String> targetLanguages; 
        private String targetSelector; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAppTranslateConfigRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.displayMode = request.displayMode;
            this.enabled = request.enabled;
            this.skipBotTranslate = request.skipBotTranslate;
            this.sourceLanguage = request.sourceLanguage;
            this.targetLanguages = request.targetLanguages;
            this.targetSelector = request.targetSelector;
        } 

        /**
         * <p>阿里云地域 ID，例如 cn-hangzhou。</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The business ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20250731233102000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The display mode of the frontend switcher. Valid values: floating (default), selector, and preset.</p>
         * 
         * <strong>example:</strong>
         * <p>floating</p>
         */
        public Builder displayMode(String displayMode) {
            this.putQueryParameter("DisplayMode", displayMode);
            this.displayMode = displayMode;
            return this;
        }

        /**
         * <p>Specifies whether the translation feature is enabled.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enabled(Boolean enabled) {
            this.putQueryParameter("Enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>Specifies whether to skip real-time translation when a crawler user agent is detected. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder skipBotTranslate(Boolean skipBotTranslate) {
            this.putQueryParameter("SkipBotTranslate", skipBotTranslate);
            this.skipBotTranslate = skipBotTranslate;
            return this;
        }

        /**
         * <p>The standard code of the website source language, such as zh-CN. This parameter is required when translation is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder sourceLanguage(String sourceLanguage) {
            this.putQueryParameter("SourceLanguage", sourceLanguage);
            this.sourceLanguage = sourceLanguage;
            return this;
        }

        /**
         * <p>The list of standard codes for enabled target languages. This parameter is required when translation is enabled and must contain at least one item.</p>
         */
        public Builder targetLanguages(java.util.List<String> targetLanguages) {
            String targetLanguagesShrink = shrink(targetLanguages, "TargetLanguages", "json");
            this.putQueryParameter("TargetLanguages", targetLanguagesShrink);
            this.targetLanguages = targetLanguages;
            return this;
        }

        /**
         * <p>The target DOM CSS selector when displayMode is set to selector.</p>
         * 
         * <strong>example:</strong>
         * <p>#lang-switch</p>
         */
        public Builder targetSelector(String targetSelector) {
            this.putQueryParameter("TargetSelector", targetSelector);
            this.targetSelector = targetSelector;
            return this;
        }

        @Override
        public UpdateAppTranslateConfigRequest build() {
            return new UpdateAppTranslateConfigRequest(this);
        } 

    } 

}
