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
 * {@link DescribeDrSitePairsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDrSitePairsResponseBody</p>
 */
public class DescribeDrSitePairsResponseBody extends TeaModel {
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
    private Long totalCount;

    private DescribeDrSitePairsResponseBody(Builder builder) {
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

    public static DescribeDrSitePairsResponseBody create() {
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
    public Long getTotalCount() {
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
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeDrSitePairsResponseBody model) {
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
         * <p>The return code. A value of 200 indicates success. A value of a numeric string indicates the corresponding error code for a failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The return message. A value of successful indicates success. A failure returns an error description.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The current page number for a paging query. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page for a paging query. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID. The ID is generated and passed through by the POP gateway for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of site pairs.</p>
         */
        public Builder sitePairs(SitePairs sitePairs) {
            this.sitePairs = sitePairs;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful. If the value is false, the gateway maps the error to an API error based on the Code and Message parameters.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>21</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeDrSitePairsResponseBody build() {
            return new DescribeDrSitePairsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDrSitePairsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDrSitePairsResponseBody</p>
     */
    public static class PrimarySiteInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DiskSizeOfProtectedServers")
        private Long diskSizeOfProtectedServers;

        @com.aliyun.core.annotation.NameInMap("DiskSizeOfShadowServers")
        private Long diskSizeOfShadowServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfProtectedServers")
        private Integer numberOfProtectedServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfRecoveryPoints")
        private Integer numberOfRecoveryPoints;

        @com.aliyun.core.annotation.NameInMap("NumberOfShadowServers")
        private Integer numberOfShadowServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfUnProtectedServers")
        private Integer numberOfUnProtectedServers;

        @com.aliyun.core.annotation.NameInMap("UserSecurityGroupId")
        private String userSecurityGroupId;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private PrimarySiteInfo(Builder builder) {
            this.diskSizeOfProtectedServers = builder.diskSizeOfProtectedServers;
            this.diskSizeOfShadowServers = builder.diskSizeOfShadowServers;
            this.numberOfProtectedServers = builder.numberOfProtectedServers;
            this.numberOfRecoveryPoints = builder.numberOfRecoveryPoints;
            this.numberOfShadowServers = builder.numberOfShadowServers;
            this.numberOfUnProtectedServers = builder.numberOfUnProtectedServers;
            this.userSecurityGroupId = builder.userSecurityGroupId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrimarySiteInfo create() {
            return builder().build();
        }

        /**
         * @return diskSizeOfProtectedServers
         */
        public Long getDiskSizeOfProtectedServers() {
            return this.diskSizeOfProtectedServers;
        }

        /**
         * @return diskSizeOfShadowServers
         */
        public Long getDiskSizeOfShadowServers() {
            return this.diskSizeOfShadowServers;
        }

        /**
         * @return numberOfProtectedServers
         */
        public Integer getNumberOfProtectedServers() {
            return this.numberOfProtectedServers;
        }

        /**
         * @return numberOfRecoveryPoints
         */
        public Integer getNumberOfRecoveryPoints() {
            return this.numberOfRecoveryPoints;
        }

        /**
         * @return numberOfShadowServers
         */
        public Integer getNumberOfShadowServers() {
            return this.numberOfShadowServers;
        }

        /**
         * @return numberOfUnProtectedServers
         */
        public Integer getNumberOfUnProtectedServers() {
            return this.numberOfUnProtectedServers;
        }

        /**
         * @return userSecurityGroupId
         */
        public String getUserSecurityGroupId() {
            return this.userSecurityGroupId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private Long diskSizeOfProtectedServers; 
            private Long diskSizeOfShadowServers; 
            private Integer numberOfProtectedServers; 
            private Integer numberOfRecoveryPoints; 
            private Integer numberOfShadowServers; 
            private Integer numberOfUnProtectedServers; 
            private String userSecurityGroupId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(PrimarySiteInfo model) {
                this.diskSizeOfProtectedServers = model.diskSizeOfProtectedServers;
                this.diskSizeOfShadowServers = model.diskSizeOfShadowServers;
                this.numberOfProtectedServers = model.numberOfProtectedServers;
                this.numberOfRecoveryPoints = model.numberOfRecoveryPoints;
                this.numberOfShadowServers = model.numberOfShadowServers;
                this.numberOfUnProtectedServers = model.numberOfUnProtectedServers;
                this.userSecurityGroupId = model.userSecurityGroupId;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The total disk capacity of protected instances in bytes. The current site pair list query operation does not return this statistical field.</p>
             * 
             * <strong>example:</strong>
             * <p>42949672960</p>
             */
            public Builder diskSizeOfProtectedServers(Long diskSizeOfProtectedServers) {
                this.diskSizeOfProtectedServers = diskSizeOfProtectedServers;
                return this;
            }

            /**
             * <p>The total disk capacity of shadow ECS instances for protected instances in bytes. This field is returned only in continuous replication disaster recovery scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>42949672960</p>
             */
            public Builder diskSizeOfShadowServers(Long diskSizeOfShadowServers) {
                this.diskSizeOfShadowServers = diskSizeOfShadowServers;
                return this;
            }

            /**
             * <p>The number of protected instances under the site pair.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder numberOfProtectedServers(Integer numberOfProtectedServers) {
                this.numberOfProtectedServers = numberOfProtectedServers;
                return this;
            }

            /**
             * <p>The number of recovery points.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder numberOfRecoveryPoints(Integer numberOfRecoveryPoints) {
                this.numberOfRecoveryPoints = numberOfRecoveryPoints;
                return this;
            }

            /**
             * <p>The number of shadow ECS instances for protected instances. This field is returned only in continuous replication disaster recovery scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder numberOfShadowServers(Integer numberOfShadowServers) {
                this.numberOfShadowServers = numberOfShadowServers;
                return this;
            }

            /**
             * <p>The number of unprotected instances under the site pair. Only ECS instances added to the site pair are counted.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder numberOfUnProtectedServers(Integer numberOfUnProtectedServers) {
                this.numberOfUnProtectedServers = numberOfUnProtectedServers;
                return this;
            }

            /**
             * <p>The security group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp1n7xtv3h1rnpxbvl</p>
             */
            public Builder userSecurityGroupId(String userSecurityGroupId) {
                this.userSecurityGroupId = userSecurityGroupId;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public PrimarySiteInfo build() {
                return new PrimarySiteInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDrSitePairsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDrSitePairsResponseBody</p>
     */
    public static class SecondarySiteInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DiskSizeOfProtectedServers")
        private Long diskSizeOfProtectedServers;

        @com.aliyun.core.annotation.NameInMap("DiskSizeOfShadowServers")
        private Long diskSizeOfShadowServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfProtectedServers")
        private Integer numberOfProtectedServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfRecoveryPoints")
        private Integer numberOfRecoveryPoints;

        @com.aliyun.core.annotation.NameInMap("NumberOfShadowServers")
        private Integer numberOfShadowServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfUnProtectedServers")
        private Integer numberOfUnProtectedServers;

        @com.aliyun.core.annotation.NameInMap("UserSecurityGroupId")
        private String userSecurityGroupId;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private SecondarySiteInfo(Builder builder) {
            this.diskSizeOfProtectedServers = builder.diskSizeOfProtectedServers;
            this.diskSizeOfShadowServers = builder.diskSizeOfShadowServers;
            this.numberOfProtectedServers = builder.numberOfProtectedServers;
            this.numberOfRecoveryPoints = builder.numberOfRecoveryPoints;
            this.numberOfShadowServers = builder.numberOfShadowServers;
            this.numberOfUnProtectedServers = builder.numberOfUnProtectedServers;
            this.userSecurityGroupId = builder.userSecurityGroupId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecondarySiteInfo create() {
            return builder().build();
        }

        /**
         * @return diskSizeOfProtectedServers
         */
        public Long getDiskSizeOfProtectedServers() {
            return this.diskSizeOfProtectedServers;
        }

        /**
         * @return diskSizeOfShadowServers
         */
        public Long getDiskSizeOfShadowServers() {
            return this.diskSizeOfShadowServers;
        }

        /**
         * @return numberOfProtectedServers
         */
        public Integer getNumberOfProtectedServers() {
            return this.numberOfProtectedServers;
        }

        /**
         * @return numberOfRecoveryPoints
         */
        public Integer getNumberOfRecoveryPoints() {
            return this.numberOfRecoveryPoints;
        }

        /**
         * @return numberOfShadowServers
         */
        public Integer getNumberOfShadowServers() {
            return this.numberOfShadowServers;
        }

        /**
         * @return numberOfUnProtectedServers
         */
        public Integer getNumberOfUnProtectedServers() {
            return this.numberOfUnProtectedServers;
        }

        /**
         * @return userSecurityGroupId
         */
        public String getUserSecurityGroupId() {
            return this.userSecurityGroupId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private Long diskSizeOfProtectedServers; 
            private Long diskSizeOfShadowServers; 
            private Integer numberOfProtectedServers; 
            private Integer numberOfRecoveryPoints; 
            private Integer numberOfShadowServers; 
            private Integer numberOfUnProtectedServers; 
            private String userSecurityGroupId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(SecondarySiteInfo model) {
                this.diskSizeOfProtectedServers = model.diskSizeOfProtectedServers;
                this.diskSizeOfShadowServers = model.diskSizeOfShadowServers;
                this.numberOfProtectedServers = model.numberOfProtectedServers;
                this.numberOfRecoveryPoints = model.numberOfRecoveryPoints;
                this.numberOfShadowServers = model.numberOfShadowServers;
                this.numberOfUnProtectedServers = model.numberOfUnProtectedServers;
                this.userSecurityGroupId = model.userSecurityGroupId;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The total disk capacity of protected instances in bytes. The current site pair list query operation does not return this statistical field.</p>
             * 
             * <strong>example:</strong>
             * <p>42949672960</p>
             */
            public Builder diskSizeOfProtectedServers(Long diskSizeOfProtectedServers) {
                this.diskSizeOfProtectedServers = diskSizeOfProtectedServers;
                return this;
            }

            /**
             * <p>The total disk capacity of shadow ECS instances for protected instances in bytes. This field is returned only in continuous replication disaster recovery scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>42949672960</p>
             */
            public Builder diskSizeOfShadowServers(Long diskSizeOfShadowServers) {
                this.diskSizeOfShadowServers = diskSizeOfShadowServers;
                return this;
            }

            /**
             * <p>The number of protected instances under the site pair.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder numberOfProtectedServers(Integer numberOfProtectedServers) {
                this.numberOfProtectedServers = numberOfProtectedServers;
                return this;
            }

            /**
             * <p>The number of recovery points.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder numberOfRecoveryPoints(Integer numberOfRecoveryPoints) {
                this.numberOfRecoveryPoints = numberOfRecoveryPoints;
                return this;
            }

            /**
             * <p>The number of shadow ECS instances for protected instances. This field is returned only in continuous replication disaster recovery scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder numberOfShadowServers(Integer numberOfShadowServers) {
                this.numberOfShadowServers = numberOfShadowServers;
                return this;
            }

            /**
             * <p>The number of unprotected instances under the site pair. Only ECS instances added to the site pair are counted.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder numberOfUnProtectedServers(Integer numberOfUnProtectedServers) {
                this.numberOfUnProtectedServers = numberOfUnProtectedServers;
                return this;
            }

            /**
             * <p>The security group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp1n7xtv3h1rnpxbvl</p>
             */
            public Builder userSecurityGroupId(String userSecurityGroupId) {
                this.userSecurityGroupId = userSecurityGroupId;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public SecondarySiteInfo build() {
                return new SecondarySiteInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDrSitePairsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDrSitePairsResponseBody</p>
     */
    public static class Statistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DiskCountOfProtectedServers")
        private Integer diskCountOfProtectedServers;

        @com.aliyun.core.annotation.NameInMap("DiskCountOfUnprotectedServers")
        private Integer diskCountOfUnprotectedServers;

        @com.aliyun.core.annotation.NameInMap("DiskSizeOfProtectedServers")
        private Long diskSizeOfProtectedServers;

        @com.aliyun.core.annotation.NameInMap("DiskSizeOfShadowServers")
        private Long diskSizeOfShadowServers;

        @com.aliyun.core.annotation.NameInMap("DiskSizeOfUnprotectedServers")
        private Long diskSizeOfUnprotectedServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfProtectedServers")
        private Integer numberOfProtectedServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfProtectionGroups")
        private Integer numberOfProtectionGroups;

        @com.aliyun.core.annotation.NameInMap("NumberOfRecoveryPoints")
        private Integer numberOfRecoveryPoints;

        @com.aliyun.core.annotation.NameInMap("NumberOfShadowServers")
        private Integer numberOfShadowServers;

        @com.aliyun.core.annotation.NameInMap("NumberOfUnProtectedServers")
        private Integer numberOfUnProtectedServers;

        private Statistics(Builder builder) {
            this.diskCountOfProtectedServers = builder.diskCountOfProtectedServers;
            this.diskCountOfUnprotectedServers = builder.diskCountOfUnprotectedServers;
            this.diskSizeOfProtectedServers = builder.diskSizeOfProtectedServers;
            this.diskSizeOfShadowServers = builder.diskSizeOfShadowServers;
            this.diskSizeOfUnprotectedServers = builder.diskSizeOfUnprotectedServers;
            this.numberOfProtectedServers = builder.numberOfProtectedServers;
            this.numberOfProtectionGroups = builder.numberOfProtectionGroups;
            this.numberOfRecoveryPoints = builder.numberOfRecoveryPoints;
            this.numberOfShadowServers = builder.numberOfShadowServers;
            this.numberOfUnProtectedServers = builder.numberOfUnProtectedServers;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Statistics create() {
            return builder().build();
        }

        /**
         * @return diskCountOfProtectedServers
         */
        public Integer getDiskCountOfProtectedServers() {
            return this.diskCountOfProtectedServers;
        }

        /**
         * @return diskCountOfUnprotectedServers
         */
        public Integer getDiskCountOfUnprotectedServers() {
            return this.diskCountOfUnprotectedServers;
        }

        /**
         * @return diskSizeOfProtectedServers
         */
        public Long getDiskSizeOfProtectedServers() {
            return this.diskSizeOfProtectedServers;
        }

        /**
         * @return diskSizeOfShadowServers
         */
        public Long getDiskSizeOfShadowServers() {
            return this.diskSizeOfShadowServers;
        }

        /**
         * @return diskSizeOfUnprotectedServers
         */
        public Long getDiskSizeOfUnprotectedServers() {
            return this.diskSizeOfUnprotectedServers;
        }

        /**
         * @return numberOfProtectedServers
         */
        public Integer getNumberOfProtectedServers() {
            return this.numberOfProtectedServers;
        }

        /**
         * @return numberOfProtectionGroups
         */
        public Integer getNumberOfProtectionGroups() {
            return this.numberOfProtectionGroups;
        }

        /**
         * @return numberOfRecoveryPoints
         */
        public Integer getNumberOfRecoveryPoints() {
            return this.numberOfRecoveryPoints;
        }

        /**
         * @return numberOfShadowServers
         */
        public Integer getNumberOfShadowServers() {
            return this.numberOfShadowServers;
        }

        /**
         * @return numberOfUnProtectedServers
         */
        public Integer getNumberOfUnProtectedServers() {
            return this.numberOfUnProtectedServers;
        }

        public static final class Builder {
            private Integer diskCountOfProtectedServers; 
            private Integer diskCountOfUnprotectedServers; 
            private Long diskSizeOfProtectedServers; 
            private Long diskSizeOfShadowServers; 
            private Long diskSizeOfUnprotectedServers; 
            private Integer numberOfProtectedServers; 
            private Integer numberOfProtectionGroups; 
            private Integer numberOfRecoveryPoints; 
            private Integer numberOfShadowServers; 
            private Integer numberOfUnProtectedServers; 

            private Builder() {
            } 

            private Builder(Statistics model) {
                this.diskCountOfProtectedServers = model.diskCountOfProtectedServers;
                this.diskCountOfUnprotectedServers = model.diskCountOfUnprotectedServers;
                this.diskSizeOfProtectedServers = model.diskSizeOfProtectedServers;
                this.diskSizeOfShadowServers = model.diskSizeOfShadowServers;
                this.diskSizeOfUnprotectedServers = model.diskSizeOfUnprotectedServers;
                this.numberOfProtectedServers = model.numberOfProtectedServers;
                this.numberOfProtectionGroups = model.numberOfProtectionGroups;
                this.numberOfRecoveryPoints = model.numberOfRecoveryPoints;
                this.numberOfShadowServers = model.numberOfShadowServers;
                this.numberOfUnProtectedServers = model.numberOfUnProtectedServers;
            } 

            /**
             * <p>The number of disks of protected instances under the site pair. The current site pair list query operation does not return this statistical field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder diskCountOfProtectedServers(Integer diskCountOfProtectedServers) {
                this.diskCountOfProtectedServers = diskCountOfProtectedServers;
                return this;
            }

            /**
             * <p>The number of disks of unprotected instances under the site pair. The current site pair list query operation does not return this statistical field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder diskCountOfUnprotectedServers(Integer diskCountOfUnprotectedServers) {
                this.diskCountOfUnprotectedServers = diskCountOfUnprotectedServers;
                return this;
            }

            /**
             * <p>The total disk capacity of protected instances in bytes. The current site pair list query operation does not return this statistical field.</p>
             * 
             * <strong>example:</strong>
             * <p>42949672960</p>
             */
            public Builder diskSizeOfProtectedServers(Long diskSizeOfProtectedServers) {
                this.diskSizeOfProtectedServers = diskSizeOfProtectedServers;
                return this;
            }

            /**
             * <p>The total disk capacity of shadow ECS instances for protected instances in bytes. This field is returned only in continuous replication disaster recovery scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>42949672960</p>
             */
            public Builder diskSizeOfShadowServers(Long diskSizeOfShadowServers) {
                this.diskSizeOfShadowServers = diskSizeOfShadowServers;
                return this;
            }

            /**
             * <p>The total disk capacity of unprotected instances under the site pair in bytes. The current site pair list query operation does not return this statistical field.</p>
             * 
             * <strong>example:</strong>
             * <p>42949672960</p>
             */
            public Builder diskSizeOfUnprotectedServers(Long diskSizeOfUnprotectedServers) {
                this.diskSizeOfUnprotectedServers = diskSizeOfUnprotectedServers;
                return this;
            }

            /**
             * <p>The number of protected instances under the site pair.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder numberOfProtectedServers(Integer numberOfProtectedServers) {
                this.numberOfProtectedServers = numberOfProtectedServers;
                return this;
            }

            /**
             * <p>The number of protection groups under the site pair. A single site pair supports up to 512 protection groups. The current site pair list query operation does not return this statistical field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder numberOfProtectionGroups(Integer numberOfProtectionGroups) {
                this.numberOfProtectionGroups = numberOfProtectionGroups;
                return this;
            }

            /**
             * <p>The number of recovery points.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder numberOfRecoveryPoints(Integer numberOfRecoveryPoints) {
                this.numberOfRecoveryPoints = numberOfRecoveryPoints;
                return this;
            }

            /**
             * <p>The number of shadow ECS instances for protected instances. This field is returned only in continuous replication disaster recovery scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder numberOfShadowServers(Integer numberOfShadowServers) {
                this.numberOfShadowServers = numberOfShadowServers;
                return this;
            }

            /**
             * <p>The number of unprotected instances under the site pair. Only ECS instances added to the site pair are counted.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder numberOfUnProtectedServers(Integer numberOfUnProtectedServers) {
                this.numberOfUnProtectedServers = numberOfUnProtectedServers;
                return this;
            }

            public Statistics build() {
                return new Statistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDrSitePairsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDrSitePairsResponseBody</p>
     */
    public static class SitePair extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowActions")
        private java.util.List<String> allowActions;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private Long createdTime;

        @com.aliyun.core.annotation.NameInMap("OrganizationId")
        private String organizationId;

        @com.aliyun.core.annotation.NameInMap("PrimaryCloudId")
        private String primaryCloudId;

        @com.aliyun.core.annotation.NameInMap("PrimaryRegionId")
        private String primaryRegionId;

        @com.aliyun.core.annotation.NameInMap("PrimarySiteInfo")
        private PrimarySiteInfo primarySiteInfo;

        @com.aliyun.core.annotation.NameInMap("PrimarySiteName")
        private String primarySiteName;

        @com.aliyun.core.annotation.NameInMap("PrimarySiteType")
        private String primarySiteType;

        @com.aliyun.core.annotation.NameInMap("PrimaryVpcId")
        private String primaryVpcId;

        @com.aliyun.core.annotation.NameInMap("ReplicationType")
        private String replicationType;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("SecondaryCloudId")
        private String secondaryCloudId;

        @com.aliyun.core.annotation.NameInMap("SecondaryRegionId")
        private String secondaryRegionId;

        @com.aliyun.core.annotation.NameInMap("SecondarySiteInfo")
        private SecondarySiteInfo secondarySiteInfo;

        @com.aliyun.core.annotation.NameInMap("SecondarySiteName")
        private String secondarySiteName;

        @com.aliyun.core.annotation.NameInMap("SecondarySiteType")
        private String secondarySiteType;

        @com.aliyun.core.annotation.NameInMap("SecondaryVpcId")
        private String secondaryVpcId;

        @com.aliyun.core.annotation.NameInMap("ServerCount")
        private Integer serverCount;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("SitePairType")
        private String sitePairType;

        @com.aliyun.core.annotation.NameInMap("Statistics")
        private Statistics statistics;

        @com.aliyun.core.annotation.NameInMap("UpgradeStatus")
        private String upgradeStatus;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private SitePair(Builder builder) {
            this.allowActions = builder.allowActions;
            this.createTime = builder.createTime;
            this.createdTime = builder.createdTime;
            this.organizationId = builder.organizationId;
            this.primaryCloudId = builder.primaryCloudId;
            this.primaryRegionId = builder.primaryRegionId;
            this.primarySiteInfo = builder.primarySiteInfo;
            this.primarySiteName = builder.primarySiteName;
            this.primarySiteType = builder.primarySiteType;
            this.primaryVpcId = builder.primaryVpcId;
            this.replicationType = builder.replicationType;
            this.resourceGroupId = builder.resourceGroupId;
            this.secondaryCloudId = builder.secondaryCloudId;
            this.secondaryRegionId = builder.secondaryRegionId;
            this.secondarySiteInfo = builder.secondarySiteInfo;
            this.secondarySiteName = builder.secondarySiteName;
            this.secondarySiteType = builder.secondarySiteType;
            this.secondaryVpcId = builder.secondaryVpcId;
            this.serverCount = builder.serverCount;
            this.sitePairId = builder.sitePairId;
            this.sitePairType = builder.sitePairType;
            this.statistics = builder.statistics;
            this.upgradeStatus = builder.upgradeStatus;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SitePair create() {
            return builder().build();
        }

        /**
         * @return allowActions
         */
        public java.util.List<String> getAllowActions() {
            return this.allowActions;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return createdTime
         */
        public Long getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return organizationId
         */
        public String getOrganizationId() {
            return this.organizationId;
        }

        /**
         * @return primaryCloudId
         */
        public String getPrimaryCloudId() {
            return this.primaryCloudId;
        }

        /**
         * @return primaryRegionId
         */
        public String getPrimaryRegionId() {
            return this.primaryRegionId;
        }

        /**
         * @return primarySiteInfo
         */
        public PrimarySiteInfo getPrimarySiteInfo() {
            return this.primarySiteInfo;
        }

        /**
         * @return primarySiteName
         */
        public String getPrimarySiteName() {
            return this.primarySiteName;
        }

        /**
         * @return primarySiteType
         */
        public String getPrimarySiteType() {
            return this.primarySiteType;
        }

        /**
         * @return primaryVpcId
         */
        public String getPrimaryVpcId() {
            return this.primaryVpcId;
        }

        /**
         * @return replicationType
         */
        public String getReplicationType() {
            return this.replicationType;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return secondaryCloudId
         */
        public String getSecondaryCloudId() {
            return this.secondaryCloudId;
        }

        /**
         * @return secondaryRegionId
         */
        public String getSecondaryRegionId() {
            return this.secondaryRegionId;
        }

        /**
         * @return secondarySiteInfo
         */
        public SecondarySiteInfo getSecondarySiteInfo() {
            return this.secondarySiteInfo;
        }

        /**
         * @return secondarySiteName
         */
        public String getSecondarySiteName() {
            return this.secondarySiteName;
        }

        /**
         * @return secondarySiteType
         */
        public String getSecondarySiteType() {
            return this.secondarySiteType;
        }

        /**
         * @return secondaryVpcId
         */
        public String getSecondaryVpcId() {
            return this.secondaryVpcId;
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
         * @return statistics
         */
        public Statistics getStatistics() {
            return this.statistics;
        }

        /**
         * @return upgradeStatus
         */
        public String getUpgradeStatus() {
            return this.upgradeStatus;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private java.util.List<String> allowActions; 
            private String createTime; 
            private Long createdTime; 
            private String organizationId; 
            private String primaryCloudId; 
            private String primaryRegionId; 
            private PrimarySiteInfo primarySiteInfo; 
            private String primarySiteName; 
            private String primarySiteType; 
            private String primaryVpcId; 
            private String replicationType; 
            private String resourceGroupId; 
            private String secondaryCloudId; 
            private String secondaryRegionId; 
            private SecondarySiteInfo secondarySiteInfo; 
            private String secondarySiteName; 
            private String secondarySiteType; 
            private String secondaryVpcId; 
            private Integer serverCount; 
            private String sitePairId; 
            private String sitePairType; 
            private Statistics statistics; 
            private String upgradeStatus; 
            private String version; 

            private Builder() {
            } 

            private Builder(SitePair model) {
                this.allowActions = model.allowActions;
                this.createTime = model.createTime;
                this.createdTime = model.createdTime;
                this.organizationId = model.organizationId;
                this.primaryCloudId = model.primaryCloudId;
                this.primaryRegionId = model.primaryRegionId;
                this.primarySiteInfo = model.primarySiteInfo;
                this.primarySiteName = model.primarySiteName;
                this.primarySiteType = model.primarySiteType;
                this.primaryVpcId = model.primaryVpcId;
                this.replicationType = model.replicationType;
                this.resourceGroupId = model.resourceGroupId;
                this.secondaryCloudId = model.secondaryCloudId;
                this.secondaryRegionId = model.secondaryRegionId;
                this.secondarySiteInfo = model.secondarySiteInfo;
                this.secondarySiteName = model.secondarySiteName;
                this.secondarySiteType = model.secondarySiteType;
                this.secondaryVpcId = model.secondaryVpcId;
                this.serverCount = model.serverCount;
                this.sitePairId = model.sitePairId;
                this.sitePairType = model.sitePairType;
                this.statistics = model.statistics;
                this.upgradeStatus = model.upgradeStatus;
                this.version = model.version;
            } 

            /**
             * <p>The list of operations that can be performed on the site pair. CreateProtectionGroup is returned only when the site pair has zone mapping, vSwitch mapping, and security group mapping. Otherwise, an empty array is returned.</p>
             */
            public Builder allowActions(java.util.List<String> allowActions) {
                this.allowActions = allowActions;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-15T03:37:11Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The creation timestamp in seconds. The value is a 10-digit UNIX timestamp in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>1739155241</p>
             */
            public Builder createdTime(Long createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The organization ID.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder organizationId(String organizationId) {
                this.organizationId = organizationId;
                return this;
            }

            /**
             * <p>The ID of the production cloud.</p>
             * 
             * <strong>example:</strong>
             * <p>uniq</p>
             */
            public Builder primaryCloudId(String primaryCloudId) {
                this.primaryCloudId = primaryCloudId;
                return this;
            }

            /**
             * <p>The region of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder primaryRegionId(String primaryRegionId) {
                this.primaryRegionId = primaryRegionId;
                return this;
            }

            /**
             * <p>The brief statistics of the production site. The current site pair list query operation returns a null object.</p>
             */
            public Builder primarySiteInfo(PrimarySiteInfo primarySiteInfo) {
                this.primarySiteInfo = primarySiteInfo;
                return this;
            }

            /**
             * <p>The name of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>Product</p>
             */
            public Builder primarySiteName(String primarySiteName) {
                this.primarySiteName = primarySiteName;
                return this;
            }

            /**
             * <p>The type of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud</p>
             */
            public Builder primarySiteType(String primarySiteType) {
                this.primarySiteType = primarySiteType;
                return this;
            }

            /**
             * <p>The VPC ID of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1yi846esc2y08m6ws</p>
             */
            public Builder primaryVpcId(String primaryVpcId) {
                this.primaryVpcId = primaryVpcId;
                return this;
            }

            /**
             * <p>The replication technology type. Valid values:</p>
             * <ul>
             * <li>hdr_ebs: Asynchronous cloud disk replication disaster recovery.</li>
             * <li>hdr_cdp: Continuous replication disaster recovery.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>hdr_ebs</p>
             */
            public Builder replicationType(String replicationType) {
                this.replicationType = replicationType;
                return this;
            }

            /**
             * <p>The ID of the resource group to which the site pair belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The ID of the disaster recovery cloud.</p>
             * 
             * <strong>example:</strong>
             * <p>uniq</p>
             */
            public Builder secondaryCloudId(String secondaryCloudId) {
                this.secondaryCloudId = secondaryCloudId;
                return this;
            }

            /**
             * <p>The region of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder secondaryRegionId(String secondaryRegionId) {
                this.secondaryRegionId = secondaryRegionId;
                return this;
            }

            /**
             * <p>The brief statistics of the disaster recovery site. The current site pair list query operation returns a null object.</p>
             */
            public Builder secondarySiteInfo(SecondarySiteInfo secondarySiteInfo) {
                this.secondarySiteInfo = secondarySiteInfo;
                return this;
            }

            /**
             * <p>The name of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>DR</p>
             */
            public Builder secondarySiteName(String secondarySiteName) {
                this.secondarySiteName = secondarySiteName;
                return this;
            }

            /**
             * <p>The type of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud</p>
             */
            public Builder secondarySiteType(String secondarySiteType) {
                this.secondarySiteType = secondarySiteType;
                return this;
            }

            /**
             * <p>The VPC ID of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-j6c9tjfhp3nd9bjxh73</p>
             */
            public Builder secondaryVpcId(String secondaryVpcId) {
                this.secondaryVpcId = secondaryVpcId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> The number of protected instances under the site pair.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder serverCount(Integer serverCount) {
                this.serverCount = serverCount;
                return this;
            }

            /**
             * <p>The ID of the site pair.</p>
             * 
             * <strong>example:</strong>
             * <p>s-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * <p>The disaster recovery type. Valid values:</p>
             * <ul>
             * <li>zone2zone: Cross-zone disaster recovery.</li>
             * <li>cloud2cloud: Cross-region disaster recovery.</li>
             * <li>cross2cloud: Cross-cloud disaster recovery.</li>
             * <li>onpremise2cloud: On-premises to Alibaba Cloud.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>zone2zone</p>
             */
            public Builder sitePairType(String sitePairType) {
                this.sitePairType = sitePairType;
                return this;
            }

            /**
             * <p>The brief statistics of the site pair.</p>
             */
            public Builder statistics(Statistics statistics) {
                this.statistics = statistics;
                return this;
            }

            /**
             * <p>The upgrade status of the site pair. Valid values:</p>
             * <ul>
             * <li>NonUpgradeable: Not upgradeable.</li>
             * <li>Upgradeable: Upgradeable.</li>
             * <li>UpgradeError: Upgrade error.</li>
             * <li>WaitForRestart: Waiting for restart.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NonUpgradeable</p>
             */
            public Builder upgradeStatus(String upgradeStatus) {
                this.upgradeStatus = upgradeStatus;
                return this;
            }

            /**
             * <p>The version of the site pair. The version increments when the site pair is modified.</p>
             * 
             * <strong>example:</strong>
             * <p>34</p>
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
     * {@link DescribeDrSitePairsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDrSitePairsResponseBody</p>
     */
    public static class SitePairs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SitePair")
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
             * <p>The list of site pairs.</p>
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
