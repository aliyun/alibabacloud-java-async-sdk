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
 * {@link GetAppTranslateConfigResponseBody} extends {@link TeaModel}
 *
 * <p>GetAppTranslateConfigResponseBody</p>
 */
public class GetAppTranslateConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("AllowRetry")
    private Boolean allowRetry;

    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.NameInMap("DynamicCode")
    private String dynamicCode;

    @com.aliyun.core.annotation.NameInMap("DynamicMessage")
    private String dynamicMessage;

    @com.aliyun.core.annotation.NameInMap("ErrorArgs")
    private java.util.List<?> errorArgs;

    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RootErrorCode")
    private String rootErrorCode;

    @com.aliyun.core.annotation.NameInMap("RootErrorMsg")
    private String rootErrorMsg;

    @com.aliyun.core.annotation.NameInMap("Synchro")
    private Boolean synchro;

    private GetAppTranslateConfigResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.allowRetry = builder.allowRetry;
        this.appName = builder.appName;
        this.dynamicCode = builder.dynamicCode;
        this.dynamicMessage = builder.dynamicMessage;
        this.errorArgs = builder.errorArgs;
        this.module = builder.module;
        this.requestId = builder.requestId;
        this.rootErrorCode = builder.rootErrorCode;
        this.rootErrorMsg = builder.rootErrorMsg;
        this.synchro = builder.synchro;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAppTranslateConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return allowRetry
     */
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return dynamicCode
     */
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    /**
     * @return dynamicMessage
     */
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    /**
     * @return errorArgs
     */
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    /**
     * @return module
     */
    public Module getModule() {
        return this.module;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return rootErrorCode
     */
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    /**
     * @return rootErrorMsg
     */
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    /**
     * @return synchro
     */
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private Boolean allowRetry; 
        private String appName; 
        private String dynamicCode; 
        private String dynamicMessage; 
        private java.util.List<?> errorArgs; 
        private Module module; 
        private String requestId; 
        private String rootErrorCode; 
        private String rootErrorMsg; 
        private Boolean synchro; 

        private Builder() {
        } 

        private Builder(GetAppTranslateConfigResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.allowRetry = model.allowRetry;
            this.appName = model.appName;
            this.dynamicCode = model.dynamicCode;
            this.dynamicMessage = model.dynamicMessage;
            this.errorArgs = model.errorArgs;
            this.module = model.module;
            this.requestId = model.requestId;
            this.rootErrorCode = model.rootErrorCode;
            this.rootErrorMsg = model.rootErrorMsg;
            this.synchro = model.synchro;
        } 

        /**
         * <p>The access denied details.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>Indicates whether retries are allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder allowRetry(Boolean allowRetry) {
            this.allowRetry = allowRetry;
            return this;
        }

        /**
         * <p>The application name.</p>
         * 
         * <strong>example:</strong>
         * <p>dewuApp</p>
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * <p>The dynamic error code.</p>
         * 
         * <strong>example:</strong>
         * <p>ERROR-oo1</p>
         */
        public Builder dynamicCode(String dynamicCode) {
            this.dynamicCode = dynamicCode;
            return this;
        }

        /**
         * <p>The dynamic error message, which is used to replace <code>%s</code> in the <strong>ErrMessage</strong> response parameter.</p>
         * <blockquote>
         * <p>If <strong>ErrMessage</strong> returns <strong>The Value of Input Parameter %s is not valid</strong> and <strong>DynamicMessage</strong> returns <strong>DtsJobId</strong>, it indicates that the <strong>DtsJobId</strong> request parameter is invalid.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM_ERROR</p>
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * <p>The error arguments returned.</p>
         */
        public Builder errorArgs(java.util.List<?> errorArgs) {
            this.errorArgs = errorArgs;
            return this;
        }

        /**
         * <p>The response data.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM.ERROR</p>
         */
        public Builder rootErrorCode(String rootErrorCode) {
            this.rootErrorCode = rootErrorCode;
            return this;
        }

        /**
         * <p>The exception message.</p>
         * 
         * <strong>example:</strong>
         * <p>System exception</p>
         */
        public Builder rootErrorMsg(String rootErrorMsg) {
            this.rootErrorMsg = rootErrorMsg;
            return this;
        }

        /**
         * <p>The reserved parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder synchro(Boolean synchro) {
            this.synchro = synchro;
            return this;
        }

        public GetAppTranslateConfigResponseBody build() {
            return new GetAppTranslateConfigResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAppTranslateConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetAppTranslateConfigResponseBody</p>
     */
    public static class Billing extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MaxLanguageCount")
        private Integer maxLanguageCount;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ShouldCharge")
        private Boolean shouldCharge;

        @com.aliyun.core.annotation.NameInMap("UnlockedLanguages")
        private java.util.List<String> unlockedLanguages;

        private Billing(Builder builder) {
            this.maxLanguageCount = builder.maxLanguageCount;
            this.mode = builder.mode;
            this.shouldCharge = builder.shouldCharge;
            this.unlockedLanguages = builder.unlockedLanguages;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Billing create() {
            return builder().build();
        }

        /**
         * @return maxLanguageCount
         */
        public Integer getMaxLanguageCount() {
            return this.maxLanguageCount;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return shouldCharge
         */
        public Boolean getShouldCharge() {
            return this.shouldCharge;
        }

        /**
         * @return unlockedLanguages
         */
        public java.util.List<String> getUnlockedLanguages() {
            return this.unlockedLanguages;
        }

        public static final class Builder {
            private Integer maxLanguageCount; 
            private String mode; 
            private Boolean shouldCharge; 
            private java.util.List<String> unlockedLanguages; 

            private Builder() {
            } 

            private Builder(Billing model) {
                this.maxLanguageCount = model.maxLanguageCount;
                this.mode = model.mode;
                this.shouldCharge = model.shouldCharge;
                this.unlockedLanguages = model.unlockedLanguages;
            } 

            /**
             * <p>The maximum number of languages. A value of null indicates no limit.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder maxLanguageCount(Integer maxLanguageCount) {
                this.maxLanguageCount = maxLanguageCount;
                return this;
            }

            /**
             * <p>The billing mode. Valid values: None, PerLanguageInspiration, and PerToken.</p>
             * 
             * <strong>example:</strong>
             * <p>PerToken</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>Specifies whether actual charges apply to newly enabled and unlocked languages in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder shouldCharge(Boolean shouldCharge) {
                this.shouldCharge = shouldCharge;
                return this;
            }

            /**
             * <p>The list of unlocked or exempted language codes.</p>
             */
            public Builder unlockedLanguages(java.util.List<String> unlockedLanguages) {
                this.unlockedLanguages = unlockedLanguages;
                return this;
            }

            public Billing build() {
                return new Billing(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAppTranslateConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetAppTranslateConfigResponseBody</p>
     */
    public static class Languages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Aliases")
        private java.util.List<String> aliases;

        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("EnglishName")
        private String englishName;

        @com.aliyun.core.annotation.NameInMap("IsCommon")
        private Boolean isCommon;

        @com.aliyun.core.annotation.NameInMap("NativeName")
        private String nativeName;

        @com.aliyun.core.annotation.NameInMap("ZhName")
        private String zhName;

        private Languages(Builder builder) {
            this.aliases = builder.aliases;
            this.code = builder.code;
            this.englishName = builder.englishName;
            this.isCommon = builder.isCommon;
            this.nativeName = builder.nativeName;
            this.zhName = builder.zhName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Languages create() {
            return builder().build();
        }

        /**
         * @return aliases
         */
        public java.util.List<String> getAliases() {
            return this.aliases;
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return englishName
         */
        public String getEnglishName() {
            return this.englishName;
        }

        /**
         * @return isCommon
         */
        public Boolean getIsCommon() {
            return this.isCommon;
        }

        /**
         * @return nativeName
         */
        public String getNativeName() {
            return this.nativeName;
        }

        /**
         * @return zhName
         */
        public String getZhName() {
            return this.zhName;
        }

        public static final class Builder {
            private java.util.List<String> aliases; 
            private String code; 
            private String englishName; 
            private Boolean isCommon; 
            private String nativeName; 
            private String zhName; 

            private Builder() {
            } 

            private Builder(Languages model) {
                this.aliases = model.aliases;
                this.code = model.code;
                this.englishName = model.englishName;
                this.isCommon = model.isCommon;
                this.nativeName = model.nativeName;
                this.zhName = model.zhName;
            } 

            /**
             * <p>The compatible legacy codes or aliases.</p>
             */
            public Builder aliases(java.util.List<String> aliases) {
                this.aliases = aliases;
                return this;
            }

            /**
             * <p>The standard BCP-47 language code.</p>
             * 
             * <strong>example:</strong>
             * <p>en-US</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The English name of the language.</p>
             * 
             * <strong>example:</strong>
             * <p>English</p>
             */
            public Builder englishName(String englishName) {
                this.englishName = englishName;
                return this;
            }

            /**
             * <p>Indicates whether the language is commonly used.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isCommon(Boolean isCommon) {
                this.isCommon = isCommon;
                return this;
            }

            /**
             * <p>The native name of the language.</p>
             * 
             * <strong>example:</strong>
             * <p>English</p>
             */
            public Builder nativeName(String nativeName) {
                this.nativeName = nativeName;
                return this;
            }

            /**
             * <p>The Chinese name of the language.</p>
             * 
             * <strong>example:</strong>
             * <p>英语</p>
             */
            public Builder zhName(String zhName) {
                this.zhName = zhName;
                return this;
            }

            public Languages build() {
                return new Languages(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAppTranslateConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetAppTranslateConfigResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Billing")
        private Billing billing;

        @com.aliyun.core.annotation.NameInMap("DisplayMode")
        private String displayMode;

        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("Languages")
        private java.util.List<Languages> languages;

        @com.aliyun.core.annotation.NameInMap("SkipBotTranslate")
        private Boolean skipBotTranslate;

        @com.aliyun.core.annotation.NameInMap("SourceLanguage")
        private String sourceLanguage;

        @com.aliyun.core.annotation.NameInMap("TargetLanguages")
        private java.util.List<String> targetLanguages;

        @com.aliyun.core.annotation.NameInMap("TargetSelector")
        private String targetSelector;

        private Module(Builder builder) {
            this.billing = builder.billing;
            this.displayMode = builder.displayMode;
            this.enabled = builder.enabled;
            this.languages = builder.languages;
            this.skipBotTranslate = builder.skipBotTranslate;
            this.sourceLanguage = builder.sourceLanguage;
            this.targetLanguages = builder.targetLanguages;
            this.targetSelector = builder.targetSelector;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return billing
         */
        public Billing getBilling() {
            return this.billing;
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
         * @return languages
         */
        public java.util.List<Languages> getLanguages() {
            return this.languages;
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

        public static final class Builder {
            private Billing billing; 
            private String displayMode; 
            private Boolean enabled; 
            private java.util.List<Languages> languages; 
            private Boolean skipBotTranslate; 
            private String sourceLanguage; 
            private java.util.List<String> targetLanguages; 
            private String targetSelector; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.billing = model.billing;
                this.displayMode = model.displayMode;
                this.enabled = model.enabled;
                this.languages = model.languages;
                this.skipBotTranslate = model.skipBotTranslate;
                this.sourceLanguage = model.sourceLanguage;
                this.targetLanguages = model.targetLanguages;
                this.targetSelector = model.targetSelector;
            } 

            /**
             * <p>The translation billing pre-check information.</p>
             */
            public Builder billing(Billing billing) {
                this.billing = billing;
                return this;
            }

            /**
             * <p>The display mode of the frontend switcher. Valid values: floating, selector, and preset.</p>
             * 
             * <strong>example:</strong>
             * <p>floating</p>
             */
            public Builder displayMode(String displayMode) {
                this.displayMode = displayMode;
                return this;
            }

            /**
             * <p>Indicates whether the translation feature is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The catalog of supported languages.</p>
             */
            public Builder languages(java.util.List<Languages> languages) {
                this.languages = languages;
                return this;
            }

            /**
             * <p>Specifies whether to skip real-time translation when a crawler user agent (UA) is matched.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder skipBotTranslate(Boolean skipBotTranslate) {
                this.skipBotTranslate = skipBotTranslate;
                return this;
            }

            /**
             * <p>The standard code of the website source language.</p>
             * 
             * <strong>example:</strong>
             * <p>zh-CN</p>
             */
            public Builder sourceLanguage(String sourceLanguage) {
                this.sourceLanguage = sourceLanguage;
                return this;
            }

            /**
             * <p>The list of standard codes for enabled target languages.</p>
             */
            public Builder targetLanguages(java.util.List<String> targetLanguages) {
                this.targetLanguages = targetLanguages;
                return this;
            }

            /**
             * <p>The target DOM CSS selector when the displayMode is set to selector.</p>
             * 
             * <strong>example:</strong>
             * <p>#lang-switch</p>
             */
            public Builder targetSelector(String targetSelector) {
                this.targetSelector = targetSelector;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
