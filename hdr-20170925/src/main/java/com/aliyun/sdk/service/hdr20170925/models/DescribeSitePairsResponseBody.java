// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeSitePairsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSitePairsResponseBody</p>
 */
public class DescribeSitePairsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SitePairs")
    private SitePairs sitePairs;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeSitePairsResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.sitePairs = builder.sitePairs;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSitePairsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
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
     * @return sitePairs
     */
    public SitePairs getSitePairs() {
        return this.sitePairs;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private SitePairs sitePairs; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeSitePairsResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.sitePairs = model.sitePairs;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>Status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>Error message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>Number of entries per page for paged query. Default value is 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Request ID</p>
         * 
         * <strong>example:</strong>
         * <p>24CFBF97-EAD7-5D53-8D50-7F9E9D20C3A3</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * SitePairs.
         */
        public Builder sitePairs(SitePairs sitePairs) {
            this.sitePairs = sitePairs;
            return this;
        }

        /**
         * <p>Indicates whether the operation succeeded.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>Total quantity.</p>
         * 
         * <strong>example:</strong>
         * <p>28</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeSitePairsResponseBody build() {
            return new DescribeSitePairsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSitePairsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairsResponseBody</p>
     */
    public static class ReplicationStatistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Critical")
        private Long critical;

        @com.aliyun.core.annotation.NameInMap("Healthy")
        private Long healthy;

        @com.aliyun.core.annotation.NameInMap("NotApplicable")
        private Long notApplicable;

        @com.aliyun.core.annotation.NameInMap("Warning")
        private Long warning;

        private ReplicationStatistics(Builder builder) {
            this.critical = builder.critical;
            this.healthy = builder.healthy;
            this.notApplicable = builder.notApplicable;
            this.warning = builder.warning;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReplicationStatistics create() {
            return builder().build();
        }

        /**
         * @return critical
         */
        public Long getCritical() {
            return this.critical;
        }

        /**
         * @return healthy
         */
        public Long getHealthy() {
            return this.healthy;
        }

        /**
         * @return notApplicable
         */
        public Long getNotApplicable() {
            return this.notApplicable;
        }

        /**
         * @return warning
         */
        public Long getWarning() {
            return this.warning;
        }

        public static final class Builder {
            private Long critical; 
            private Long healthy; 
            private Long notApplicable; 
            private Long warning; 

            private Builder() {
            } 

            private Builder(ReplicationStatistics model) {
                this.critical = model.critical;
                this.healthy = model.healthy;
                this.notApplicable = model.notApplicable;
                this.warning = model.warning;
            } 

            /**
             * Critical.
             */
            public Builder critical(Long critical) {
                this.critical = critical;
                return this;
            }

            /**
             * Healthy.
             */
            public Builder healthy(Long healthy) {
                this.healthy = healthy;
                return this;
            }

            /**
             * NotApplicable.
             */
            public Builder notApplicable(Long notApplicable) {
                this.notApplicable = notApplicable;
                return this;
            }

            /**
             * Warning.
             */
            public Builder warning(Long warning) {
                this.warning = warning;
                return this;
            }

            public ReplicationStatistics build() {
                return new ReplicationStatistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSitePairsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairsResponseBody</p>
     */
    public static class SitePair extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CloudSiteName")
        private String cloudSiteName;

        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private Long createdTime;

        @com.aliyun.core.annotation.NameInMap("LocalSiteName")
        private String localSiteName;

        @com.aliyun.core.annotation.NameInMap("PrimarySiteId")
        private String primarySiteId;

        @com.aliyun.core.annotation.NameInMap("PrimarySiteName")
        private String primarySiteName;

        @com.aliyun.core.annotation.NameInMap("ReplicationStatistics")
        private ReplicationStatistics replicationStatistics;

        @com.aliyun.core.annotation.NameInMap("SecondarySiteId")
        private String secondarySiteId;

        @com.aliyun.core.annotation.NameInMap("SecondarySiteName")
        private String secondarySiteName;

        @com.aliyun.core.annotation.NameInMap("ServerCount")
        private Integer serverCount;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("SitePairType")
        private String sitePairType;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private SitePair(Builder builder) {
            this.cloudSiteName = builder.cloudSiteName;
            this.createdTime = builder.createdTime;
            this.localSiteName = builder.localSiteName;
            this.primarySiteId = builder.primarySiteId;
            this.primarySiteName = builder.primarySiteName;
            this.replicationStatistics = builder.replicationStatistics;
            this.secondarySiteId = builder.secondarySiteId;
            this.secondarySiteName = builder.secondarySiteName;
            this.serverCount = builder.serverCount;
            this.sitePairId = builder.sitePairId;
            this.sitePairType = builder.sitePairType;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SitePair create() {
            return builder().build();
        }

        /**
         * @return cloudSiteName
         */
        public String getCloudSiteName() {
            return this.cloudSiteName;
        }

        /**
         * @return createdTime
         */
        public Long getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return localSiteName
         */
        public String getLocalSiteName() {
            return this.localSiteName;
        }

        /**
         * @return primarySiteId
         */
        public String getPrimarySiteId() {
            return this.primarySiteId;
        }

        /**
         * @return primarySiteName
         */
        public String getPrimarySiteName() {
            return this.primarySiteName;
        }

        /**
         * @return replicationStatistics
         */
        public ReplicationStatistics getReplicationStatistics() {
            return this.replicationStatistics;
        }

        /**
         * @return secondarySiteId
         */
        public String getSecondarySiteId() {
            return this.secondarySiteId;
        }

        /**
         * @return secondarySiteName
         */
        public String getSecondarySiteName() {
            return this.secondarySiteName;
        }

        /**
         * @return serverCount
         */
        public Integer getServerCount() {
            return this.serverCount;
        }

        /**
         * @return sitePairId
         */
        public String getSitePairId() {
            return this.sitePairId;
        }

        /**
         * @return sitePairType
         */
        public String getSitePairType() {
            return this.sitePairType;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String cloudSiteName; 
            private Long createdTime; 
            private String localSiteName; 
            private String primarySiteId; 
            private String primarySiteName; 
            private ReplicationStatistics replicationStatistics; 
            private String secondarySiteId; 
            private String secondarySiteName; 
            private Integer serverCount; 
            private String sitePairId; 
            private String sitePairType; 
            private String version; 

            private Builder() {
            } 

            private Builder(SitePair model) {
                this.cloudSiteName = model.cloudSiteName;
                this.createdTime = model.createdTime;
                this.localSiteName = model.localSiteName;
                this.primarySiteId = model.primarySiteId;
                this.primarySiteName = model.primarySiteName;
                this.replicationStatistics = model.replicationStatistics;
                this.secondarySiteId = model.secondarySiteId;
                this.secondarySiteName = model.secondarySiteName;
                this.serverCount = model.serverCount;
                this.sitePairId = model.sitePairId;
                this.sitePairType = model.sitePairType;
                this.version = model.version;
            } 

            /**
             * CloudSiteName.
             */
            public Builder cloudSiteName(String cloudSiteName) {
                this.cloudSiteName = cloudSiteName;
                return this;
            }

            /**
             * CreatedTime.
             */
            public Builder createdTime(Long createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * LocalSiteName.
             */
            public Builder localSiteName(String localSiteName) {
                this.localSiteName = localSiteName;
                return this;
            }

            /**
             * PrimarySiteId.
             */
            public Builder primarySiteId(String primarySiteId) {
                this.primarySiteId = primarySiteId;
                return this;
            }

            /**
             * PrimarySiteName.
             */
            public Builder primarySiteName(String primarySiteName) {
                this.primarySiteName = primarySiteName;
                return this;
            }

            /**
             * ReplicationStatistics.
             */
            public Builder replicationStatistics(ReplicationStatistics replicationStatistics) {
                this.replicationStatistics = replicationStatistics;
                return this;
            }

            /**
             * SecondarySiteId.
             */
            public Builder secondarySiteId(String secondarySiteId) {
                this.secondarySiteId = secondarySiteId;
                return this;
            }

            /**
             * SecondarySiteName.
             */
            public Builder secondarySiteName(String secondarySiteName) {
                this.secondarySiteName = secondarySiteName;
                return this;
            }

            /**
             * ServerCount.
             */
            public Builder serverCount(Integer serverCount) {
                this.serverCount = serverCount;
                return this;
            }

            /**
             * SitePairId.
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * SitePairType.
             */
            public Builder sitePairType(String sitePairType) {
                this.sitePairType = sitePairType;
                return this;
            }

            /**
             * Version.
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public SitePair build() {
                return new SitePair(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSitePairsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairsResponseBody</p>
     */
    public static class SitePairs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("sitePair")
        private java.util.List<SitePair> sitePair;

        private SitePairs(Builder builder) {
            this.sitePair = builder.sitePair;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SitePairs create() {
            return builder().build();
        }

        /**
         * @return sitePair
         */
        public java.util.List<SitePair> getSitePair() {
            return this.sitePair;
        }

        public static final class Builder {
            private java.util.List<SitePair> sitePair; 

            private Builder() {
            } 

            private Builder(SitePairs model) {
                this.sitePair = model.sitePair;
            } 

            /**
             * sitePair.
             */
            public Builder sitePair(java.util.List<SitePair> sitePair) {
                this.sitePair = sitePair;
                return this;
            }

            public SitePairs build() {
                return new SitePairs(this);
            } 

        } 

    }
}
