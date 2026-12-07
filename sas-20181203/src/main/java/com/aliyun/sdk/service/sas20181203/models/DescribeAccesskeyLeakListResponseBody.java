// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeAccesskeyLeakListResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAccesskeyLeakListResponseBody</p>
 */
public class DescribeAccesskeyLeakListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessKeyLeakList")
    private java.util.List<AccessKeyLeakList> accessKeyLeakList;

    @com.aliyun.core.annotation.NameInMap("AkLeakCount")
    private Integer akLeakCount;

    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("GmtLast")
    @Deprecated
    private Long gmtLast;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeAccesskeyLeakListResponseBody(Builder builder) {
        this.accessKeyLeakList = builder.accessKeyLeakList;
        this.akLeakCount = builder.akLeakCount;
        this.currentPage = builder.currentPage;
        this.gmtLast = builder.gmtLast;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAccesskeyLeakListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessKeyLeakList
     */
    public java.util.List<AccessKeyLeakList> getAccessKeyLeakList() {
        return this.accessKeyLeakList;
    }

    /**
     * @return akLeakCount
     */
    public Integer getAkLeakCount() {
        return this.akLeakCount;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return gmtLast
     */
    public Long getGmtLast() {
        return this.gmtLast;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<AccessKeyLeakList> accessKeyLeakList; 
        private Integer akLeakCount; 
        private Integer currentPage; 
        private Long gmtLast; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeAccesskeyLeakListResponseBody model) {
            this.accessKeyLeakList = model.accessKeyLeakList;
            this.akLeakCount = model.akLeakCount;
            this.currentPage = model.currentPage;
            this.gmtLast = model.gmtLast;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of detailed AccessKey leak information.</p>
         */
        public Builder accessKeyLeakList(java.util.List<AccessKeyLeakList> accessKeyLeakList) {
            this.accessKeyLeakList = accessKeyLeakList;
            return this;
        }

        /**
         * <p>The number of unprocessed AccessKey leak records.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder akLeakCount(Integer akLeakCount) {
            this.akLeakCount = akLeakCount;
            return this;
        }

        /**
         * <p>The page number of the current page in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
         * 
         * <strong>example:</strong>
         * <p>1612357897000</p>
         */
        public Builder gmtLast(Long gmtLast) {
            this.gmtLast = gmtLast;
            return this;
        }

        /**
         * <p>The maximum number of entries returned on each page in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The unique identifier generated by Alibaba Cloud for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>B37C9052-A73E-4707-A024-9247702852BE</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of queried AccessKey leak records.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeAccesskeyLeakListResponseBody build() {
            return new DescribeAccesskeyLeakListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAccesskeyLeakListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAccesskeyLeakListResponseBody</p>
     */
    public static class AccessKeyLeakList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccesskeyId")
        private String accesskeyId;

        @com.aliyun.core.annotation.NameInMap("AliUserName")
        private String aliUserName;

        @com.aliyun.core.annotation.NameInMap("Asset")
        private String asset;

        @com.aliyun.core.annotation.NameInMap("DealTime")
        private String dealTime;

        @com.aliyun.core.annotation.NameInMap("DealType")
        private String dealType;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private Long gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        @com.aliyun.core.annotation.NameInMap("UserType")
        private String userType;

        private AccessKeyLeakList(Builder builder) {
            this.accesskeyId = builder.accesskeyId;
            this.aliUserName = builder.aliUserName;
            this.asset = builder.asset;
            this.dealTime = builder.dealTime;
            this.dealType = builder.dealType;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.status = builder.status;
            this.type = builder.type;
            this.url = builder.url;
            this.userType = builder.userType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessKeyLeakList create() {
            return builder().build();
        }

        /**
         * @return accesskeyId
         */
        public String getAccesskeyId() {
            return this.accesskeyId;
        }

        /**
         * @return aliUserName
         */
        public String getAliUserName() {
            return this.aliUserName;
        }

        /**
         * @return asset
         */
        public String getAsset() {
            return this.asset;
        }

        /**
         * @return dealTime
         */
        public String getDealTime() {
            return this.dealTime;
        }

        /**
         * @return dealType
         */
        public String getDealType() {
            return this.dealType;
        }

        /**
         * @return gmtModified
         */
        public Long getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        /**
         * @return userType
         */
        public String getUserType() {
            return this.userType;
        }

        public static final class Builder {
            private String accesskeyId; 
            private String aliUserName; 
            private String asset; 
            private String dealTime; 
            private String dealType; 
            private Long gmtModified; 
            private Long id; 
            private String status; 
            private String type; 
            private String url; 
            private String userType; 

            private Builder() {
            } 

            private Builder(AccessKeyLeakList model) {
                this.accesskeyId = model.accesskeyId;
                this.aliUserName = model.aliUserName;
                this.asset = model.asset;
                this.dealTime = model.dealTime;
                this.dealType = model.dealType;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.status = model.status;
                this.type = model.type;
                this.url = model.url;
                this.userType = model.userType;
            } 

            /**
             * <p>The leaked AccessKey ID.</p>
             * 
             * <strong>example:</strong>
             * <p>yourAccessKeyID</p>
             */
            public Builder accesskeyId(String accesskeyId) {
                this.accesskeyId = accesskeyId;
                return this;
            }

            /**
             * <p>The name of the affected Alibaba Cloud account.</p>
             * 
             * <strong>example:</strong>
             * <p>testAccountName</p>
             */
            public Builder aliUserName(String aliUserName) {
                this.aliUserName = aliUserName;
                return this;
            }

            /**
             * <p>The platform where the asset resides. The value is fixed as <strong>cloud platform</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>Cloud platform</p>
             */
            public Builder asset(String asset) {
                this.asset = asset;
                return this;
            }

            /**
             * <p>The time when the AccessKey leak information was processed.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-03 21:23:38</p>
             */
            public Builder dealTime(String dealTime) {
                this.dealTime = dealTime;
                return this;
            }

            /**
             * <p>The processing method for the AccessKey leak information. Valid values:</p>
             * <ul>
             * <li><strong>pending</strong>: Unprocessed.</li>
             * <li><strong>manual</strong>: Manually processed.</li>
             * <li><strong>disable</strong>: Disabled.</li>
             * <li><strong>add-whitelist</strong>: Added to the whitelist.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>pending</p>
             */
            public Builder dealType(String dealType) {
                this.dealType = dealType;
                return this;
            }

            /**
             * <p>The time when the AccessKey leak was first discovered. This parameter is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1612357897000</p>
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The primary key ID in the database.</p>
             * 
             * <strong>example:</strong>
             * <p>389357</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The processing status of the leaked AccessKey information. Valid values:</p>
             * <ul>
             * <li><strong>pending</strong>: Unprocessed.</li>
             * <li><strong>dealed</strong>: Processed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>pending</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The type of the leaked information. The value is fixed as <strong>AccessKey</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>AccessKey</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The URL of the external platform where the AccessKey leak information was discovered.</p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * <p>The type of the account to which the leaked AccessKey belongs. Valid values:</p>
             * <ul>
             * <li><strong>master</strong>: Alibaba Cloud account.</li>
             * <li><strong>ram</strong>: Resource Access Management (RAM) user.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>master</p>
             */
            public Builder userType(String userType) {
                this.userType = userType;
                return this;
            }

            public AccessKeyLeakList build() {
                return new AccessKeyLeakList(this);
            } 

        } 

    }
}
