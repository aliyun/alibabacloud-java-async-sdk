// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link GetFindingsStatisticsResponseBody} extends {@link TeaModel}
 *
 * <p>GetFindingsStatisticsResponseBody</p>
 */
public class GetFindingsStatisticsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FindingsStatistics")
    private FindingsStatistics findingsStatistics;

    @com.aliyun.core.annotation.NameInMap("LastUpdatedTime")
    private String lastUpdatedTime;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetFindingsStatisticsResponseBody(Builder builder) {
        this.findingsStatistics = builder.findingsStatistics;
        this.lastUpdatedTime = builder.lastUpdatedTime;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFindingsStatisticsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return findingsStatistics
     */
    public FindingsStatistics getFindingsStatistics() {
        return this.findingsStatistics;
    }

    /**
     * @return lastUpdatedTime
     */
    public String getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private FindingsStatistics findingsStatistics; 
        private String lastUpdatedTime; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetFindingsStatisticsResponseBody model) {
            this.findingsStatistics = model.findingsStatistics;
            this.lastUpdatedTime = model.lastUpdatedTime;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The statistics details of the findings.</p>
         */
        public Builder findingsStatistics(FindingsStatistics findingsStatistics) {
            this.findingsStatistics = findingsStatistics;
            return this;
        }

        /**
         * <p>The last update time of the statistics. The time is in ISO 8601 format and in the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-01T10:00:00Z</p>
         */
        public Builder lastUpdatedTime(String lastUpdatedTime) {
            this.lastUpdatedTime = lastUpdatedTime;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetFindingsStatisticsResponseBody build() {
            return new GetFindingsStatisticsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetFindingsStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingsStatisticsResponseBody</p>
     */
    public static class ExternalAccessFindingsStatistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ResourceTypeStatistics")
        private java.util.Map<String, FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue> resourceTypeStatistics;

        @com.aliyun.core.annotation.NameInMap("TotalActiveFindings")
        private Long totalActiveFindings;

        @com.aliyun.core.annotation.NameInMap("TotalArchivedFindings")
        private Long totalArchivedFindings;

        @com.aliyun.core.annotation.NameInMap("TotalResolvedFindings")
        private Long totalResolvedFindings;

        private ExternalAccessFindingsStatistics(Builder builder) {
            this.resourceTypeStatistics = builder.resourceTypeStatistics;
            this.totalActiveFindings = builder.totalActiveFindings;
            this.totalArchivedFindings = builder.totalArchivedFindings;
            this.totalResolvedFindings = builder.totalResolvedFindings;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExternalAccessFindingsStatistics create() {
            return builder().build();
        }

        /**
         * @return resourceTypeStatistics
         */
        public java.util.Map<String, FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue> getResourceTypeStatistics() {
            return this.resourceTypeStatistics;
        }

        /**
         * @return totalActiveFindings
         */
        public Long getTotalActiveFindings() {
            return this.totalActiveFindings;
        }

        /**
         * @return totalArchivedFindings
         */
        public Long getTotalArchivedFindings() {
            return this.totalArchivedFindings;
        }

        /**
         * @return totalResolvedFindings
         */
        public Long getTotalResolvedFindings() {
            return this.totalResolvedFindings;
        }

        public static final class Builder {
            private java.util.Map<String, FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue> resourceTypeStatistics; 
            private Long totalActiveFindings; 
            private Long totalArchivedFindings; 
            private Long totalResolvedFindings; 

            private Builder() {
            } 

            private Builder(ExternalAccessFindingsStatistics model) {
                this.resourceTypeStatistics = model.resourceTypeStatistics;
                this.totalActiveFindings = model.totalActiveFindings;
                this.totalArchivedFindings = model.totalArchivedFindings;
                this.totalResolvedFindings = model.totalResolvedFindings;
            } 

            /**
             * <p>The statistics information of analysis results for each resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ACS::RAM::Role&quot;:{&quot;TotalActiveCrossAccount&quot;:10,&quot;TotalActivePublic&quot;:5}}</p>
             */
            public Builder resourceTypeStatistics(java.util.Map<String, FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue> resourceTypeStatistics) {
                this.resourceTypeStatistics = resourceTypeStatistics;
                return this;
            }

            /**
             * <p>The total number of active findings.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalActiveFindings(Long totalActiveFindings) {
                this.totalActiveFindings = totalActiveFindings;
                return this;
            }

            /**
             * <p>The total number of archived findings.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder totalArchivedFindings(Long totalArchivedFindings) {
                this.totalArchivedFindings = totalArchivedFindings;
                return this;
            }

            /**
             * <p>The total number of resolved findings.</p>
             * 
             * <strong>example:</strong>
             * <p>400</p>
             */
            public Builder totalResolvedFindings(Long totalResolvedFindings) {
                this.totalResolvedFindings = totalResolvedFindings;
                return this;
            }

            public ExternalAccessFindingsStatistics build() {
                return new ExternalAccessFindingsStatistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingsStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingsStatisticsResponseBody</p>
     */
    public static class OverPrivilegedTypeStatistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActiveFindingsCount")
        private Long activeFindingsCount;

        @com.aliyun.core.annotation.NameInMap("OverPrivilegedType")
        private String overPrivilegedType;

        private OverPrivilegedTypeStatistics(Builder builder) {
            this.activeFindingsCount = builder.activeFindingsCount;
            this.overPrivilegedType = builder.overPrivilegedType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedTypeStatistics create() {
            return builder().build();
        }

        /**
         * @return activeFindingsCount
         */
        public Long getActiveFindingsCount() {
            return this.activeFindingsCount;
        }

        /**
         * @return overPrivilegedType
         */
        public String getOverPrivilegedType() {
            return this.overPrivilegedType;
        }

        public static final class Builder {
            private Long activeFindingsCount; 
            private String overPrivilegedType; 

            private Builder() {
            } 

            private Builder(OverPrivilegedTypeStatistics model) {
                this.activeFindingsCount = model.activeFindingsCount;
                this.overPrivilegedType = model.overPrivilegedType;
            } 

            /**
             * <p>The number of active findings for the type.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder activeFindingsCount(Long activeFindingsCount) {
                this.activeFindingsCount = activeFindingsCount;
                return this;
            }

            /**
             * <p>The over-privileged finding type.</p>
             * 
             * <strong>example:</strong>
             * <p>SuperUser</p>
             */
            public Builder overPrivilegedType(String overPrivilegedType) {
                this.overPrivilegedType = overPrivilegedType;
                return this;
            }

            public OverPrivilegedTypeStatistics build() {
                return new OverPrivilegedTypeStatistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingsStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingsStatisticsResponseBody</p>
     */
    public static class TopAccounts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountId")
        private String accountId;

        @com.aliyun.core.annotation.NameInMap("ActiveFindingsCount")
        private Long activeFindingsCount;

        @com.aliyun.core.annotation.NameInMap("Details")
        private java.util.Map<String, Long> details;

        private TopAccounts(Builder builder) {
            this.accountId = builder.accountId;
            this.activeFindingsCount = builder.activeFindingsCount;
            this.details = builder.details;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TopAccounts create() {
            return builder().build();
        }

        /**
         * @return accountId
         */
        public String getAccountId() {
            return this.accountId;
        }

        /**
         * @return activeFindingsCount
         */
        public Long getActiveFindingsCount() {
            return this.activeFindingsCount;
        }

        /**
         * @return details
         */
        public java.util.Map<String, Long> getDetails() {
            return this.details;
        }

        public static final class Builder {
            private String accountId; 
            private Long activeFindingsCount; 
            private java.util.Map<String, Long> details; 

            private Builder() {
            } 

            private Builder(TopAccounts model) {
                this.accountId = model.accountId;
                this.activeFindingsCount = model.activeFindingsCount;
                this.details = model.details;
            } 

            /**
             * <p>The ID of the Alibaba Cloud account.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789012345</p>
             */
            public Builder accountId(String accountId) {
                this.accountId = accountId;
                return this;
            }

            /**
             * <p>The number of active findings for the account.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder activeFindingsCount(Long activeFindingsCount) {
                this.activeFindingsCount = activeFindingsCount;
                return this;
            }

            /**
             * <p>The number of active findings for each finding type.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;SuperUser&quot;:10,&quot;SuperRole&quot;:3}</p>
             */
            public Builder details(java.util.Map<String, Long> details) {
                this.details = details;
                return this;
            }

            public TopAccounts build() {
                return new TopAccounts(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingsStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingsStatisticsResponseBody</p>
     */
    public static class OverPrivilegedFindingsStatistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OverPrivilegedTypeStatistics")
        private java.util.List<OverPrivilegedTypeStatistics> overPrivilegedTypeStatistics;

        @com.aliyun.core.annotation.NameInMap("TopAccounts")
        private java.util.List<TopAccounts> topAccounts;

        @com.aliyun.core.annotation.NameInMap("TotalActiveFindings")
        private Long totalActiveFindings;

        @com.aliyun.core.annotation.NameInMap("TotalArchivedFindings")
        private Long totalArchivedFindings;

        @com.aliyun.core.annotation.NameInMap("TotalResolvedFindings")
        private Long totalResolvedFindings;

        private OverPrivilegedFindingsStatistics(Builder builder) {
            this.overPrivilegedTypeStatistics = builder.overPrivilegedTypeStatistics;
            this.topAccounts = builder.topAccounts;
            this.totalActiveFindings = builder.totalActiveFindings;
            this.totalArchivedFindings = builder.totalArchivedFindings;
            this.totalResolvedFindings = builder.totalResolvedFindings;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedFindingsStatistics create() {
            return builder().build();
        }

        /**
         * @return overPrivilegedTypeStatistics
         */
        public java.util.List<OverPrivilegedTypeStatistics> getOverPrivilegedTypeStatistics() {
            return this.overPrivilegedTypeStatistics;
        }

        /**
         * @return topAccounts
         */
        public java.util.List<TopAccounts> getTopAccounts() {
            return this.topAccounts;
        }

        /**
         * @return totalActiveFindings
         */
        public Long getTotalActiveFindings() {
            return this.totalActiveFindings;
        }

        /**
         * @return totalArchivedFindings
         */
        public Long getTotalArchivedFindings() {
            return this.totalArchivedFindings;
        }

        /**
         * @return totalResolvedFindings
         */
        public Long getTotalResolvedFindings() {
            return this.totalResolvedFindings;
        }

        public static final class Builder {
            private java.util.List<OverPrivilegedTypeStatistics> overPrivilegedTypeStatistics; 
            private java.util.List<TopAccounts> topAccounts; 
            private Long totalActiveFindings; 
            private Long totalArchivedFindings; 
            private Long totalResolvedFindings; 

            private Builder() {
            } 

            private Builder(OverPrivilegedFindingsStatistics model) {
                this.overPrivilegedTypeStatistics = model.overPrivilegedTypeStatistics;
                this.topAccounts = model.topAccounts;
                this.totalActiveFindings = model.totalActiveFindings;
                this.totalArchivedFindings = model.totalArchivedFindings;
                this.totalResolvedFindings = model.totalResolvedFindings;
            } 

            /**
             * <p>The list of over-privileged finding types and their counts.</p>
             */
            public Builder overPrivilegedTypeStatistics(java.util.List<OverPrivilegedTypeStatistics> overPrivilegedTypeStatistics) {
                this.overPrivilegedTypeStatistics = overPrivilegedTypeStatistics;
                return this;
            }

            /**
             * <p>The information about the top 10 Alibaba Cloud accounts with the most active findings. This parameter is returned only when the scope is set to RD. If the scope is set to Account, an empty value is returned.</p>
             */
            public Builder topAccounts(java.util.List<TopAccounts> topAccounts) {
                this.topAccounts = topAccounts;
                return this;
            }

            /**
             * <p>The total number of active findings.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalActiveFindings(Long totalActiveFindings) {
                this.totalActiveFindings = totalActiveFindings;
                return this;
            }

            /**
             * <p>The total number of archived findings.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder totalArchivedFindings(Long totalArchivedFindings) {
                this.totalArchivedFindings = totalArchivedFindings;
                return this;
            }

            /**
             * <p>The total number of resolved findings.</p>
             * 
             * <strong>example:</strong>
             * <p>400</p>
             */
            public Builder totalResolvedFindings(Long totalResolvedFindings) {
                this.totalResolvedFindings = totalResolvedFindings;
                return this;
            }

            public OverPrivilegedFindingsStatistics build() {
                return new OverPrivilegedFindingsStatistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingsStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingsStatisticsResponseBody</p>
     */
    public static class FindingsStatistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExternalAccessFindingsStatistics")
        private ExternalAccessFindingsStatistics externalAccessFindingsStatistics;

        @com.aliyun.core.annotation.NameInMap("OverPrivilegedFindingsStatistics")
        private OverPrivilegedFindingsStatistics overPrivilegedFindingsStatistics;

        private FindingsStatistics(Builder builder) {
            this.externalAccessFindingsStatistics = builder.externalAccessFindingsStatistics;
            this.overPrivilegedFindingsStatistics = builder.overPrivilegedFindingsStatistics;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FindingsStatistics create() {
            return builder().build();
        }

        /**
         * @return externalAccessFindingsStatistics
         */
        public ExternalAccessFindingsStatistics getExternalAccessFindingsStatistics() {
            return this.externalAccessFindingsStatistics;
        }

        /**
         * @return overPrivilegedFindingsStatistics
         */
        public OverPrivilegedFindingsStatistics getOverPrivilegedFindingsStatistics() {
            return this.overPrivilegedFindingsStatistics;
        }

        public static final class Builder {
            private ExternalAccessFindingsStatistics externalAccessFindingsStatistics; 
            private OverPrivilegedFindingsStatistics overPrivilegedFindingsStatistics; 

            private Builder() {
            } 

            private Builder(FindingsStatistics model) {
                this.externalAccessFindingsStatistics = model.externalAccessFindingsStatistics;
                this.overPrivilegedFindingsStatistics = model.overPrivilegedFindingsStatistics;
            } 

            /**
             * <p>The statistics information of analysis results for the ExternalAccess analyzer.</p>
             */
            public Builder externalAccessFindingsStatistics(ExternalAccessFindingsStatistics externalAccessFindingsStatistics) {
                this.externalAccessFindingsStatistics = externalAccessFindingsStatistics;
                return this;
            }

            /**
             * <p>The statistics information of analysis results for the OverPrivileged analyzer.</p>
             */
            public Builder overPrivilegedFindingsStatistics(OverPrivilegedFindingsStatistics overPrivilegedFindingsStatistics) {
                this.overPrivilegedFindingsStatistics = overPrivilegedFindingsStatistics;
                return this;
            }

            public FindingsStatistics build() {
                return new FindingsStatistics(this);
            } 

        } 

    }
}
