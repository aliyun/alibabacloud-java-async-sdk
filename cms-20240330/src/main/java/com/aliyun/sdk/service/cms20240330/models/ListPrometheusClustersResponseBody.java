// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListPrometheusClustersResponseBody} extends {@link TeaModel}
 *
 * <p>ListPrometheusClustersResponseBody</p>
 */
public class ListPrometheusClustersResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    @com.aliyun.core.annotation.Validation(maximum = 100)
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("prometheusClusters")
    private java.util.List<PrometheusClusters> prometheusClusters;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListPrometheusClustersResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.prometheusClusters = builder.prometheusClusters;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPrometheusClustersResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return prometheusClusters
     */
    public java.util.List<PrometheusClusters> getPrometheusClusters() {
        return this.prometheusClusters;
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
        private Integer maxResults; 
        private String nextToken; 
        private java.util.List<PrometheusClusters> prometheusClusters; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListPrometheusClustersResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.prometheusClusters = model.prometheusClusters;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of records to return.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next query.</p>
         * 
         * <strong>example:</strong>
         * <p>00112233445566778899aabbccddeeff00112233445566778899aabbccddeeff00112233445566778899aabbccddeeff</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The list of Prometheus clusters.</p>
         */
        public Builder prometheusClusters(java.util.List<PrometheusClusters> prometheusClusters) {
            this.prometheusClusters = prometheusClusters;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>123-0F43-23423-AC43-34234</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of instances.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListPrometheusClustersResponseBody build() {
            return new ListPrometheusClustersResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListPrometheusClustersResponseBody} extends {@link TeaModel}
     *
     * <p>ListPrometheusClustersResponseBody</p>
     */
    public static class PrometheusClusters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("etlVersion")
        private String etlVersion;

        @com.aliyun.core.annotation.NameInMap("paymentType")
        private String paymentType;

        @com.aliyun.core.annotation.NameInMap("prometheusClusterName")
        private String prometheusClusterName;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("replicas")
        private Integer replicas;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        private PrometheusClusters(Builder builder) {
            this.createTime = builder.createTime;
            this.etlVersion = builder.etlVersion;
            this.paymentType = builder.paymentType;
            this.prometheusClusterName = builder.prometheusClusterName;
            this.regionId = builder.regionId;
            this.replicas = builder.replicas;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrometheusClusters create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return etlVersion
         */
        public String getEtlVersion() {
            return this.etlVersion;
        }

        /**
         * @return paymentType
         */
        public String getPaymentType() {
            return this.paymentType;
        }

        /**
         * @return prometheusClusterName
         */
        public String getPrometheusClusterName() {
            return this.prometheusClusterName;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return replicas
         */
        public Integer getReplicas() {
            return this.replicas;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private String createTime; 
            private String etlVersion; 
            private String paymentType; 
            private String prometheusClusterName; 
            private String regionId; 
            private Integer replicas; 
            private String userId; 

            private Builder() {
            } 

            private Builder(PrometheusClusters model) {
                this.createTime = model.createTime;
                this.etlVersion = model.etlVersion;
                this.paymentType = model.paymentType;
                this.prometheusClusterName = model.prometheusClusterName;
                this.regionId = model.regionId;
                this.replicas = model.replicas;
                this.userId = model.userId;
            } 

            /**
             * <p>The time when the instance was created. The time is in UTC+0 and formatted as yyyy-MM-ddTHH:mmZ.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-07-22T02:16:38Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The ETL hash algorithm.</p>
             * 
             * <strong>example:</strong>
             * <p>base64</p>
             */
            public Builder etlVersion(String etlVersion) {
                this.etlVersion = etlVersion;
                return this;
            }

            /**
             * <p>The billing method. Valid values:</p>
             * <ul>
             * <li>POSTPAY: Pay-as-you-go based on the number of metrics.</li>
             * <li>POSTPAY_GB: Pay-as-you-go based on the amount of written data.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>POSTPAY</p>
             */
            public Builder paymentType(String paymentType) {
                this.paymentType = paymentType;
                return this;
            }

            /**
             * <p>The name of the Prometheus cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>name1</p>
             */
            public Builder prometheusClusterName(String prometheusClusterName) {
                this.prometheusClusterName = prometheusClusterName;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shenzhen-finance-1</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The number of replicas.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder replicas(Integer replicas) {
                this.replicas = replicas;
                return this;
            }

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123xxx</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public PrometheusClusters build() {
                return new PrometheusClusters(this);
            } 

        } 

    }
}
