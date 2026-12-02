// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link QuerySmsAppIcpRecordResponseBody} extends {@link TeaModel}
 *
 * <p>QuerySmsAppIcpRecordResponseBody</p>
 */
public class QuerySmsAppIcpRecordResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private QuerySmsAppIcpRecordResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QuerySmsAppIcpRecordResponseBody create() {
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
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private String code; 
        private java.util.List<Data> data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(QuerySmsAppIcpRecordResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The details of the access denial.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The request status code.</p>
         * <ul>
         * <li>A value of OK indicates that the request is successful.</li>
         * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.htm">Error codes</a>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of app ICP filing entity details.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The description of the status code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>C9955E63-8BFF-101D-80A1-E6998DFEFF1A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether the operation is successful. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: The operation is successful.</p>
         * </li>
         * <li><p><strong>false</strong>: The operation fails.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public QuerySmsAppIcpRecordResponseBody build() {
            return new QuerySmsAppIcpRecordResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QuerySmsAppIcpRecordResponseBody} extends {@link TeaModel}
     *
     * <p>QuerySmsAppIcpRecordResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppApprovalDate")
        private String appApprovalDate;

        @com.aliyun.core.annotation.NameInMap("AppIcpLicenseNumber")
        private String appIcpLicenseNumber;

        @com.aliyun.core.annotation.NameInMap("AppIcpRecordId")
        private Long appIcpRecordId;

        @com.aliyun.core.annotation.NameInMap("AppIcpRecordPic")
        private String appIcpRecordPic;

        @com.aliyun.core.annotation.NameInMap("AppIcpRecordPicUrl")
        private String appIcpRecordPicUrl;

        @com.aliyun.core.annotation.NameInMap("AppPrincipalUnitName")
        private String appPrincipalUnitName;

        @com.aliyun.core.annotation.NameInMap("AppRuntimePic")
        private String appRuntimePic;

        @com.aliyun.core.annotation.NameInMap("AppRuntimePicUrl")
        private String appRuntimePicUrl;

        @com.aliyun.core.annotation.NameInMap("AppServiceName")
        private String appServiceName;

        @com.aliyun.core.annotation.NameInMap("AppStoreDownloadPic")
        private String appStoreDownloadPic;

        @com.aliyun.core.annotation.NameInMap("AppStoreDownloadPicUrl")
        private String appStoreDownloadPicUrl;

        @com.aliyun.core.annotation.NameInMap("Domain")
        private String domain;

        private Data(Builder builder) {
            this.appApprovalDate = builder.appApprovalDate;
            this.appIcpLicenseNumber = builder.appIcpLicenseNumber;
            this.appIcpRecordId = builder.appIcpRecordId;
            this.appIcpRecordPic = builder.appIcpRecordPic;
            this.appIcpRecordPicUrl = builder.appIcpRecordPicUrl;
            this.appPrincipalUnitName = builder.appPrincipalUnitName;
            this.appRuntimePic = builder.appRuntimePic;
            this.appRuntimePicUrl = builder.appRuntimePicUrl;
            this.appServiceName = builder.appServiceName;
            this.appStoreDownloadPic = builder.appStoreDownloadPic;
            this.appStoreDownloadPicUrl = builder.appStoreDownloadPicUrl;
            this.domain = builder.domain;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return appApprovalDate
         */
        public String getAppApprovalDate() {
            return this.appApprovalDate;
        }

        /**
         * @return appIcpLicenseNumber
         */
        public String getAppIcpLicenseNumber() {
            return this.appIcpLicenseNumber;
        }

        /**
         * @return appIcpRecordId
         */
        public Long getAppIcpRecordId() {
            return this.appIcpRecordId;
        }

        /**
         * @return appIcpRecordPic
         */
        public String getAppIcpRecordPic() {
            return this.appIcpRecordPic;
        }

        /**
         * @return appIcpRecordPicUrl
         */
        public String getAppIcpRecordPicUrl() {
            return this.appIcpRecordPicUrl;
        }

        /**
         * @return appPrincipalUnitName
         */
        public String getAppPrincipalUnitName() {
            return this.appPrincipalUnitName;
        }

        /**
         * @return appRuntimePic
         */
        public String getAppRuntimePic() {
            return this.appRuntimePic;
        }

        /**
         * @return appRuntimePicUrl
         */
        public String getAppRuntimePicUrl() {
            return this.appRuntimePicUrl;
        }

        /**
         * @return appServiceName
         */
        public String getAppServiceName() {
            return this.appServiceName;
        }

        /**
         * @return appStoreDownloadPic
         */
        public String getAppStoreDownloadPic() {
            return this.appStoreDownloadPic;
        }

        /**
         * @return appStoreDownloadPicUrl
         */
        public String getAppStoreDownloadPicUrl() {
            return this.appStoreDownloadPicUrl;
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
        }

        public static final class Builder {
            private String appApprovalDate; 
            private String appIcpLicenseNumber; 
            private Long appIcpRecordId; 
            private String appIcpRecordPic; 
            private String appIcpRecordPicUrl; 
            private String appPrincipalUnitName; 
            private String appRuntimePic; 
            private String appRuntimePicUrl; 
            private String appServiceName; 
            private String appStoreDownloadPic; 
            private String appStoreDownloadPicUrl; 
            private String domain; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.appApprovalDate = model.appApprovalDate;
                this.appIcpLicenseNumber = model.appIcpLicenseNumber;
                this.appIcpRecordId = model.appIcpRecordId;
                this.appIcpRecordPic = model.appIcpRecordPic;
                this.appIcpRecordPicUrl = model.appIcpRecordPicUrl;
                this.appPrincipalUnitName = model.appPrincipalUnitName;
                this.appRuntimePic = model.appRuntimePic;
                this.appRuntimePicUrl = model.appRuntimePicUrl;
                this.appServiceName = model.appServiceName;
                this.appStoreDownloadPic = model.appStoreDownloadPic;
                this.appStoreDownloadPicUrl = model.appStoreDownloadPicUrl;
                this.domain = model.domain;
            } 

            /**
             * <p>The approval date in the YYYY-MM-DD format.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-01-01</p>
             */
            public Builder appApprovalDate(String appApprovalDate) {
                this.appApprovalDate = appApprovalDate;
                return this;
            }

            /**
             * <p>The ICP filing number or license number.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder appIcpLicenseNumber(String appIcpLicenseNumber) {
                this.appIcpLicenseNumber = appIcpLicenseNumber;
                return this;
            }

            /**
             * <p>The app ICP filing material ID.</p>
             * 
             * <strong>example:</strong>
             * <p>51</p>
             */
            public Builder appIcpRecordId(Long appIcpRecordId) {
                this.appIcpRecordId = appIcpRecordId;
                return this;
            }

            /**
             * <p>The file key of the app ICP filing screenshot returned by OSS.</p>
             * 
             * <strong>example:</strong>
             * <p>10000025<em><strong><strong>02/ac181696-</strong></strong>-49c6-90dc-50689267aa00_mhsjd8b8_17****</em>662348.jpeg</p>
             */
            public Builder appIcpRecordPic(String appIcpRecordPic) {
                this.appIcpRecordPic = appIcpRecordPic;
                return this;
            }

            /**
             * <p>The URL of the app ICP filing screenshot.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://alicom-fc-media.oss-cn-zhangjiakou.aliyuncs.com/100000****50802/afde****-496d-46e4-899d-b43758****8_mhk9oz0p_176224****542.png?Expires=1762****6&OSSAccessKeyId=bypFN****73PsLI&Signature=BygI9X****h7%2FXmFIo****FB2c%3D">https://alicom-fc-media.oss-cn-zhangjiakou.aliyuncs.com/100000****50802/afde****-496d-46e4-899d-b43758****8_mhk9oz0p_176224****542.png?Expires=1762****6&amp;OSSAccessKeyId=bypFN****73PsLI&amp;Signature=BygI9X****h7%2FXmFIo****FB2c%3D</a></p>
             */
            public Builder appIcpRecordPicUrl(String appIcpRecordPicUrl) {
                this.appIcpRecordPicUrl = appIcpRecordPicUrl;
                return this;
            }

            /**
             * <p>The name of the organizer.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud</p>
             */
            public Builder appPrincipalUnitName(String appPrincipalUnitName) {
                this.appPrincipalUnitName = appPrincipalUnitName;
                return this;
            }

            /**
             * <p>The OSS key of the app runtime screenshot.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample value</p>
             */
            public Builder appRuntimePic(String appRuntimePic) {
                this.appRuntimePic = appRuntimePic;
                return this;
            }

            /**
             * <p>The URL of the app runtime screenshot.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample value</p>
             */
            public Builder appRuntimePicUrl(String appRuntimePicUrl) {
                this.appRuntimePicUrl = appRuntimePicUrl;
                return this;
            }

            /**
             * <p>The app service name.</p>
             * 
             * <strong>example:</strong>
             * <p>Test</p>
             */
            public Builder appServiceName(String appServiceName) {
                this.appServiceName = appServiceName;
                return this;
            }

            /**
             * <p>The OSS key of the app store download screenshot.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample value</p>
             */
            public Builder appStoreDownloadPic(String appStoreDownloadPic) {
                this.appStoreDownloadPic = appStoreDownloadPic;
                return this;
            }

            /**
             * <p>The URL of the app store download screenshot.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample value</p>
             */
            public Builder appStoreDownloadPicUrl(String appStoreDownloadPicUrl) {
                this.appStoreDownloadPicUrl = appStoreDownloadPicUrl;
                return this;
            }

            /**
             * <p>The link to the app in the app store.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://apps.apple.com/cn/app/%E9%98%BF%E9%87%8C%E4%BA%91/id981011420">https://apps.apple.com/cn/app/%E9%98%BF%E9%87%8C%E4%BA%91/id981011420</a></p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
