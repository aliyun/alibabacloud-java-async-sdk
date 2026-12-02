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
 * {@link QueryRCSAssetListResponseBody} extends {@link TeaModel}
 *
 * <p>QueryRCSAssetListResponseBody</p>
 */
public class QueryRCSAssetListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private QueryRCSAssetListResponseBody(Builder builder) {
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

    public static QueryRCSAssetListResponseBody create() {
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
    public Data getData() {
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
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(QueryRCSAssetListResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The detailed information returned when access is denied.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The request status code. OK indicates that the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The paginated response data.</p>
         */
        public Builder data(Data data) {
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
         * <p>A90E4451-FED7-49D2-87C8-00700A8C4D0D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful.</p>
         * <ul>
         * <li><strong>true</strong>: The call was successful.</li>
         * <li><strong>false</strong>: The call failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public QueryRCSAssetListResponseBody build() {
            return new QueryRCSAssetListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryRCSAssetListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryRCSAssetListResponseBody</p>
     */
    public static class AuditFailInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetFileAuditFailReason")
        private String assetFileAuditFailReason;

        @com.aliyun.core.annotation.NameInMap("ThumbnailFileAuditFailReason")
        private String thumbnailFileAuditFailReason;

        private AuditFailInfo(Builder builder) {
            this.assetFileAuditFailReason = builder.assetFileAuditFailReason;
            this.thumbnailFileAuditFailReason = builder.thumbnailFileAuditFailReason;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuditFailInfo create() {
            return builder().build();
        }

        /**
         * @return assetFileAuditFailReason
         */
        public String getAssetFileAuditFailReason() {
            return this.assetFileAuditFailReason;
        }

        /**
         * @return thumbnailFileAuditFailReason
         */
        public String getThumbnailFileAuditFailReason() {
            return this.thumbnailFileAuditFailReason;
        }

        public static final class Builder {
            private String assetFileAuditFailReason; 
            private String thumbnailFileAuditFailReason; 

            private Builder() {
            } 

            private Builder(AuditFailInfo model) {
                this.assetFileAuditFailReason = model.assetFileAuditFailReason;
                this.thumbnailFileAuditFailReason = model.thumbnailFileAuditFailReason;
            } 

            /**
             * <p>The review failure reason for the asset file.</p>
             * 
             * <strong>example:</strong>
             * <p>Image resolution is too low</p>
             */
            public Builder assetFileAuditFailReason(String assetFileAuditFailReason) {
                this.assetFileAuditFailReason = assetFileAuditFailReason;
                return this;
            }

            /**
             * <p>The review failure reason for the thumbnail file.</p>
             * 
             * <strong>example:</strong>
             * <p>Thumbnail format is not supported</p>
             */
            public Builder thumbnailFileAuditFailReason(String thumbnailFileAuditFailReason) {
                this.thumbnailFileAuditFailReason = thumbnailFileAuditFailReason;
                return this;
            }

            public AuditFailInfo build() {
                return new AuditFailInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryRCSAssetListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryRCSAssetListResponseBody</p>
     */
    public static class AuditStatusList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuditFailInfo")
        private AuditFailInfo auditFailInfo;

        @com.aliyun.core.annotation.NameInMap("AuditStatus")
        private Long auditStatus;

        @com.aliyun.core.annotation.NameInMap("BizProductType")
        private Long bizProductType;

        @com.aliyun.core.annotation.NameInMap("Carrier")
        private Long carrier;

        private AuditStatusList(Builder builder) {
            this.auditFailInfo = builder.auditFailInfo;
            this.auditStatus = builder.auditStatus;
            this.bizProductType = builder.bizProductType;
            this.carrier = builder.carrier;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuditStatusList create() {
            return builder().build();
        }

        /**
         * @return auditFailInfo
         */
        public AuditFailInfo getAuditFailInfo() {
            return this.auditFailInfo;
        }

        /**
         * @return auditStatus
         */
        public Long getAuditStatus() {
            return this.auditStatus;
        }

        /**
         * @return bizProductType
         */
        public Long getBizProductType() {
            return this.bizProductType;
        }

        /**
         * @return carrier
         */
        public Long getCarrier() {
            return this.carrier;
        }

        public static final class Builder {
            private AuditFailInfo auditFailInfo; 
            private Long auditStatus; 
            private Long bizProductType; 
            private Long carrier; 

            private Builder() {
            } 

            private Builder(AuditStatusList model) {
                this.auditFailInfo = model.auditFailInfo;
                this.auditStatus = model.auditStatus;
                this.bizProductType = model.bizProductType;
                this.carrier = model.carrier;
            } 

            /**
             * <p>The review failure information. This parameter has a value only when auditStatus is 2.</p>
             */
            public Builder auditFailInfo(AuditFailInfo auditFailInfo) {
                this.auditFailInfo = auditFailInfo;
                return this;
            }

            /**
             * <p>The aggregated review status. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: under review.</li>
             * <li><strong>1</strong>: approved.</li>
             * <li><strong>2</strong>: rejected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder auditStatus(Long auditStatus) {
                this.auditStatus = auditStatus;
                return this;
            }

            /**
             * <p>The product type. Valid values:</p>
             * <ul>
             * <li><strong>10</strong>: 5G notification.</li>
             * <li><strong>11</strong>: 5G marketing.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder bizProductType(Long bizProductType) {
                this.bizProductType = bizProductType;
                return this;
            }

            /**
             * <p>The carrier. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: China Mobile.</li>
             * <li><strong>2</strong>: China Unicom.</li>
             * <li><strong>3</strong>: China Telecom.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder carrier(Long carrier) {
                this.carrier = carrier;
                return this;
            }

            public AuditStatusList build() {
                return new AuditStatusList(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryRCSAssetListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryRCSAssetListResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetCode")
        private String assetCode;

        @com.aliyun.core.annotation.NameInMap("AssetFileSize")
        private Long assetFileSize;

        @com.aliyun.core.annotation.NameInMap("AssetFileType")
        private Long assetFileType;

        @com.aliyun.core.annotation.NameInMap("AssetFileUrl")
        private String assetFileUrl;

        @com.aliyun.core.annotation.NameInMap("AuditStatusList")
        private java.util.List<AuditStatusList> auditStatusList;

        @com.aliyun.core.annotation.NameInMap("ExpireStatus")
        private Long expireStatus;

        @com.aliyun.core.annotation.NameInMap("LastUsedDays")
        private String lastUsedDays;

        @com.aliyun.core.annotation.NameInMap("SignName")
        private String signName;

        @com.aliyun.core.annotation.NameInMap("ThumbnailFileUrl")
        private String thumbnailFileUrl;

        private List(Builder builder) {
            this.assetCode = builder.assetCode;
            this.assetFileSize = builder.assetFileSize;
            this.assetFileType = builder.assetFileType;
            this.assetFileUrl = builder.assetFileUrl;
            this.auditStatusList = builder.auditStatusList;
            this.expireStatus = builder.expireStatus;
            this.lastUsedDays = builder.lastUsedDays;
            this.signName = builder.signName;
            this.thumbnailFileUrl = builder.thumbnailFileUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return assetCode
         */
        public String getAssetCode() {
            return this.assetCode;
        }

        /**
         * @return assetFileSize
         */
        public Long getAssetFileSize() {
            return this.assetFileSize;
        }

        /**
         * @return assetFileType
         */
        public Long getAssetFileType() {
            return this.assetFileType;
        }

        /**
         * @return assetFileUrl
         */
        public String getAssetFileUrl() {
            return this.assetFileUrl;
        }

        /**
         * @return auditStatusList
         */
        public java.util.List<AuditStatusList> getAuditStatusList() {
            return this.auditStatusList;
        }

        /**
         * @return expireStatus
         */
        public Long getExpireStatus() {
            return this.expireStatus;
        }

        /**
         * @return lastUsedDays
         */
        public String getLastUsedDays() {
            return this.lastUsedDays;
        }

        /**
         * @return signName
         */
        public String getSignName() {
            return this.signName;
        }

        /**
         * @return thumbnailFileUrl
         */
        public String getThumbnailFileUrl() {
            return this.thumbnailFileUrl;
        }

        public static final class Builder {
            private String assetCode; 
            private Long assetFileSize; 
            private Long assetFileType; 
            private String assetFileUrl; 
            private java.util.List<AuditStatusList> auditStatusList; 
            private Long expireStatus; 
            private String lastUsedDays; 
            private String signName; 
            private String thumbnailFileUrl; 

            private Builder() {
            } 

            private Builder(List model) {
                this.assetCode = model.assetCode;
                this.assetFileSize = model.assetFileSize;
                this.assetFileType = model.assetFileType;
                this.assetFileUrl = model.assetFileUrl;
                this.auditStatusList = model.auditStatusList;
                this.expireStatus = model.expireStatus;
                this.lastUsedDays = model.lastUsedDays;
                this.signName = model.signName;
                this.thumbnailFileUrl = model.thumbnailFileUrl;
            } 

            /**
             * <p>The asset code.</p>
             * 
             * <strong>example:</strong>
             * <p>ASSET_1721932656000a1b2c3</p>
             */
            public Builder assetCode(String assetCode) {
                this.assetCode = assetCode;
                return this;
            }

            /**
             * <p>The asset file size, in kB.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder assetFileSize(Long assetFileSize) {
                this.assetFileSize = assetFileSize;
                return this;
            }

            /**
             * <p>The asset file type. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: image.</li>
             * <li><strong>2</strong>: audio.</li>
             * <li><strong>3</strong>: video.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder assetFileType(Long assetFileType) {
                this.assetFileType = assetFileType;
                return this;
            }

            /**
             * <p>The downloadable OSS URL of the asset file, which contains a signature and an expiration time.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://oss.example.com/asset.jpg">https://oss.example.com/asset.jpg</a></p>
             */
            public Builder assetFileUrl(String assetFileUrl) {
                this.assetFileUrl = assetFileUrl;
                return this;
            }

            /**
             * <p>The list of review statuses aggregated by carrier and product type.</p>
             */
            public Builder auditStatusList(java.util.List<AuditStatusList> auditStatusList) {
                this.auditStatusList = auditStatusList;
                return this;
            }

            /**
             * <p>The expiration status. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: not expired.</li>
             * <li><strong>1</strong>: expired.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder expireStatus(Long expireStatus) {
                this.expireStatus = expireStatus;
                return this;
            }

            /**
             * <p>The number of days since the asset was last used.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder lastUsedDays(String lastUsedDays) {
                this.lastUsedDays = lastUsedDays;
                return this;
            }

            /**
             * <p>The signature name.</p>
             * 
             * <strong>example:</strong>
             * <p>Chinese_Signature</p>
             */
            public Builder signName(String signName) {
                this.signName = signName;
                return this;
            }

            /**
             * <p>The downloadable OSS URL of the thumbnail file, which contains a signature and an expiration time.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://oss.example.com/thumb.jpg">https://oss.example.com/thumb.jpg</a></p>
             */
            public Builder thumbnailFileUrl(String thumbnailFileUrl) {
                this.thumbnailFileUrl = thumbnailFileUrl;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryRCSAssetListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryRCSAssetListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("List")
        private java.util.List<List> list;

        @com.aliyun.core.annotation.NameInMap("PageNo")
        private Long pageNo;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        private Data(Builder builder) {
            this.list = builder.list;
            this.pageNo = builder.pageNo;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return list
         */
        public java.util.List<List> getList() {
            return this.list;
        }

        /**
         * @return pageNo
         */
        public Long getPageNo() {
            return this.pageNo;
        }

        /**
         * @return pageSize
         */
        public Long getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private java.util.List<List> list; 
            private Long pageNo; 
            private Long pageSize; 
            private Long total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.list = model.list;
                this.pageNo = model.pageNo;
                this.pageSize = model.pageSize;
                this.total = model.total;
            } 

            /**
             * <p>The list of assets.</p>
             */
            public Builder list(java.util.List<List> list) {
                this.list = list;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNo(Long pageNo) {
                this.pageNo = pageNo;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of assets.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
