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
 * {@link TranslateChannelDraftResponseBody} extends {@link TeaModel}
 *
 * <p>TranslateChannelDraftResponseBody</p>
 */
public class TranslateChannelDraftResponseBody extends TeaModel {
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

    private TranslateChannelDraftResponseBody(Builder builder) {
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

    public static TranslateChannelDraftResponseBody create() {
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

        private Builder(TranslateChannelDraftResponseBody model) {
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
         * <p>The detailed reason why access is denied.</p>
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
         * <p>The name of the application to query.</p>
         * 
         * <strong>example:</strong>
         * <p>ish-intelligence-store-platform-admin-web</p>
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * <p>The dynamic code. This field is currently unused and can be ignored.</p>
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
         * <p>abc</p>
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * <p>The invalid parameters.</p>
         */
        public Builder errorArgs(java.util.List<?> errorArgs) {
            this.errorArgs = errorArgs;
            return this;
        }

        /**
         * <p>Indicates whether the deletion is successful.</p>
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
         * <p>Indicates whether the request is processed synchronously.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder synchro(Boolean synchro) {
            this.synchro = synchro;
            return this;
        }

        public TranslateChannelDraftResponseBody build() {
            return new TranslateChannelDraftResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TranslateChannelDraftResponseBody} extends {@link TeaModel}
     *
     * <p>TranslateChannelDraftResponseBody</p>
     */
    public static class CoverImages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MaterialFileId")
        private String materialFileId;

        @com.aliyun.core.annotation.NameInMap("OssUrl")
        private String ossUrl;

        @com.aliyun.core.annotation.NameInMap("SortOrder")
        private Integer sortOrder;

        private CoverImages(Builder builder) {
            this.materialFileId = builder.materialFileId;
            this.ossUrl = builder.ossUrl;
            this.sortOrder = builder.sortOrder;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CoverImages create() {
            return builder().build();
        }

        /**
         * @return materialFileId
         */
        public String getMaterialFileId() {
            return this.materialFileId;
        }

        /**
         * @return ossUrl
         */
        public String getOssUrl() {
            return this.ossUrl;
        }

        /**
         * @return sortOrder
         */
        public Integer getSortOrder() {
            return this.sortOrder;
        }

        public static final class Builder {
            private String materialFileId; 
            private String ossUrl; 
            private Integer sortOrder; 

            private Builder() {
            } 

            private Builder(CoverImages model) {
                this.materialFileId = model.materialFileId;
                this.ossUrl = model.ossUrl;
                this.sortOrder = model.sortOrder;
            } 

            /**
             * <p>The ID of the file in the material center.</p>
             * 
             * <strong>example:</strong>
             * <p>material-file-demo-001</p>
             */
            public Builder materialFileId(String materialFileId) {
                this.materialFileId = materialFileId;
                return this;
            }

            /**
             * <p>The CDN URL of the image.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://anchashiscan.oss-cn-hangzhou.aliyuncs.com/prodpopscanBnlK054f</p>
             */
            public Builder ossUrl(String ossUrl) {
                this.ossUrl = ossUrl;
                return this;
            }

            /**
             * <p>The sort order.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder sortOrder(Integer sortOrder) {
                this.sortOrder = sortOrder;
                return this;
            }

            public CoverImages build() {
                return new CoverImages(this);
            } 

        } 

    }
    /**
     * 
     * {@link TranslateChannelDraftResponseBody} extends {@link TeaModel}
     *
     * <p>TranslateChannelDraftResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdaptStatus")
        private String adaptStatus;

        @com.aliyun.core.annotation.NameInMap("AdaptedContent")
        private String adaptedContent;

        @com.aliyun.core.annotation.NameInMap("AdaptedTitle")
        private String adaptedTitle;

        @com.aliyun.core.annotation.NameInMap("Channel")
        private String channel;

        @com.aliyun.core.annotation.NameInMap("ChannelAccount")
        private String channelAccount;

        @com.aliyun.core.annotation.NameInMap("ChannelAccountName")
        private String channelAccountName;

        @com.aliyun.core.annotation.NameInMap("ChannelName")
        private String channelName;

        @com.aliyun.core.annotation.NameInMap("ChannelType")
        private String channelType;

        @com.aliyun.core.annotation.NameInMap("CoverImages")
        private java.util.List<CoverImages> coverImages;

        @com.aliyun.core.annotation.NameInMap("DraftId")
        private String draftId;

        @com.aliyun.core.annotation.NameInMap("DraftVersion")
        private Long draftVersion;

        @com.aliyun.core.annotation.NameInMap("ExternalId")
        private String externalId;

        @com.aliyun.core.annotation.NameInMap("ExternalUrl")
        private String externalUrl;

        @com.aliyun.core.annotation.NameInMap("FailReason")
        private String failReason;

        @com.aliyun.core.annotation.NameInMap("PublishConfig")
        private String publishConfig;

        @com.aliyun.core.annotation.NameInMap("PublishedAt")
        private Long publishedAt;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Module(Builder builder) {
            this.adaptStatus = builder.adaptStatus;
            this.adaptedContent = builder.adaptedContent;
            this.adaptedTitle = builder.adaptedTitle;
            this.channel = builder.channel;
            this.channelAccount = builder.channelAccount;
            this.channelAccountName = builder.channelAccountName;
            this.channelName = builder.channelName;
            this.channelType = builder.channelType;
            this.coverImages = builder.coverImages;
            this.draftId = builder.draftId;
            this.draftVersion = builder.draftVersion;
            this.externalId = builder.externalId;
            this.externalUrl = builder.externalUrl;
            this.failReason = builder.failReason;
            this.publishConfig = builder.publishConfig;
            this.publishedAt = builder.publishedAt;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return adaptStatus
         */
        public String getAdaptStatus() {
            return this.adaptStatus;
        }

        /**
         * @return adaptedContent
         */
        public String getAdaptedContent() {
            return this.adaptedContent;
        }

        /**
         * @return adaptedTitle
         */
        public String getAdaptedTitle() {
            return this.adaptedTitle;
        }

        /**
         * @return channel
         */
        public String getChannel() {
            return this.channel;
        }

        /**
         * @return channelAccount
         */
        public String getChannelAccount() {
            return this.channelAccount;
        }

        /**
         * @return channelAccountName
         */
        public String getChannelAccountName() {
            return this.channelAccountName;
        }

        /**
         * @return channelName
         */
        public String getChannelName() {
            return this.channelName;
        }

        /**
         * @return channelType
         */
        public String getChannelType() {
            return this.channelType;
        }

        /**
         * @return coverImages
         */
        public java.util.List<CoverImages> getCoverImages() {
            return this.coverImages;
        }

        /**
         * @return draftId
         */
        public String getDraftId() {
            return this.draftId;
        }

        /**
         * @return draftVersion
         */
        public Long getDraftVersion() {
            return this.draftVersion;
        }

        /**
         * @return externalId
         */
        public String getExternalId() {
            return this.externalId;
        }

        /**
         * @return externalUrl
         */
        public String getExternalUrl() {
            return this.externalUrl;
        }

        /**
         * @return failReason
         */
        public String getFailReason() {
            return this.failReason;
        }

        /**
         * @return publishConfig
         */
        public String getPublishConfig() {
            return this.publishConfig;
        }

        /**
         * @return publishedAt
         */
        public Long getPublishedAt() {
            return this.publishedAt;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String adaptStatus; 
            private String adaptedContent; 
            private String adaptedTitle; 
            private String channel; 
            private String channelAccount; 
            private String channelAccountName; 
            private String channelName; 
            private String channelType; 
            private java.util.List<CoverImages> coverImages; 
            private String draftId; 
            private Long draftVersion; 
            private String externalId; 
            private String externalUrl; 
            private String failReason; 
            private String publishConfig; 
            private Long publishedAt; 
            private String status; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.adaptStatus = model.adaptStatus;
                this.adaptedContent = model.adaptedContent;
                this.adaptedTitle = model.adaptedTitle;
                this.channel = model.channel;
                this.channelAccount = model.channelAccount;
                this.channelAccountName = model.channelAccountName;
                this.channelName = model.channelName;
                this.channelType = model.channelType;
                this.coverImages = model.coverImages;
                this.draftId = model.draftId;
                this.draftVersion = model.draftVersion;
                this.externalId = model.externalId;
                this.externalUrl = model.externalUrl;
                this.failReason = model.failReason;
                this.publishConfig = model.publishConfig;
                this.publishedAt = model.publishedAt;
                this.status = model.status;
            } 

            /**
             * <p>The AI adaptation status. Valid values: NONE, ADAPTING, DONE, and FAILED.</p>
             * 
             * <strong>example:</strong>
             * <p>DONE</p>
             */
            public Builder adaptStatus(String adaptStatus) {
                this.adaptStatus = adaptStatus;
                return this;
            }

            /**
             * <p>The adapted content for the channel.</p>
             * 
             * <strong>example:</strong>
             * <p>Introduces the main features and usage of the website</p>
             */
            public Builder adaptedContent(String adaptedContent) {
                this.adaptedContent = adaptedContent;
                return this;
            }

            /**
             * <p>The adapted title for the channel.</p>
             * 
             * <strong>example:</strong>
             * <p>Website features and user guide</p>
             */
            public Builder adaptedTitle(String adaptedTitle) {
                this.adaptedTitle = adaptedTitle;
                return this;
            }

            /**
             * <p>The channel enumeration.</p>
             * 
             * <strong>example:</strong>
             * <p>WECHAT</p>
             */
            public Builder channel(String channel) {
                this.channel = channel;
                return this;
            }

            /**
             * <p>The snapshot of the publishing account.</p>
             * 
             * <strong>example:</strong>
             * <p>social-account-demo-001</p>
             */
            public Builder channelAccount(String channelAccount) {
                this.channelAccount = channelAccount;
                return this;
            }

            /**
             * <p>The display name of the publishing account.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample publishing account</p>
             */
            public Builder channelAccountName(String channelAccountName) {
                this.channelAccountName = channelAccountName;
                return this;
            }

            /**
             * <p>The display name of the channel.</p>
             * 
             * <strong>example:</strong>
             * <p>channel_905</p>
             */
            public Builder channelName(String channelName) {
                this.channelName = channelName;
                return this;
            }

            /**
             * <p>The type of the channel. Valid values: DOMESTIC, OVERSEA, and INTERNAL.</p>
             * 
             * <strong>example:</strong>
             * <p>wechat</p>
             */
            public Builder channelType(String channelType) {
                this.channelType = channelType;
                return this;
            }

            /**
             * <p>The list of cover images for the channel.</p>
             */
            public Builder coverImages(java.util.List<CoverImages> coverImages) {
                this.coverImages = coverImages;
                return this;
            }

            /**
             * <p>The ID of the channel draft.</p>
             * 
             * <strong>example:</strong>
             * <p>85e219ef-c458-4a0d-a249-2776864143bb</p>
             */
            public Builder draftId(String draftId) {
                this.draftId = draftId;
                return this;
            }

            /**
             * <p>The version of the current website draft. This value is empty or 0 for legacy batches.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder draftVersion(Long draftVersion) {
                this.draftVersion = draftVersion;
                return this;
            }

            /**
             * <p>The ID returned by the platform.</p>
             * 
             * <strong>example:</strong>
             * <p>a367d19c02ff004ac20a7b2078066fe1f370</p>
             */
            public Builder externalId(String externalId) {
                this.externalId = externalId;
                return this;
            }

            /**
             * <p>The redirect URL of the platform.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://net-video.mistong.com:10160/api/preview/video/2026/02/02/7181627703f6437480a7bffe8ed1e7b0_20260202100338.mp4">https://net-video.mistong.com:10160/api/preview/video/2026/02/02/7181627703f6437480a7bffe8ed1e7b0_20260202100338.mp4</a></p>
             */
            public Builder externalUrl(String externalUrl) {
                this.externalUrl = externalUrl;
                return this;
            }

            /**
             * <p>The reason for the failure.</p>
             * 
             * <strong>example:</strong>
             * <p>Invalid parameter</p>
             */
            public Builder failReason(String failReason) {
                this.failReason = failReason;
                return this;
            }

            /**
             * <p>The JSON string of channel-specific publishing fields.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder publishConfig(String publishConfig) {
                this.publishConfig = publishConfig;
                return this;
            }

            /**
             * <p>The publishing time. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225600000</p>
             */
            public Builder publishedAt(Long publishedAt) {
                this.publishedAt = publishedAt;
                return this;
            }

            /**
             * <p>The status. Valid values: EDITING, PUBLISHING, SUCCESS, and FAILED.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
