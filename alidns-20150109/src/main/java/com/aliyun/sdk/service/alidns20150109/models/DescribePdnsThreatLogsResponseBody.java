// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribePdnsThreatLogsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribePdnsThreatLogsResponseBody</p>
 */
public class DescribePdnsThreatLogsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Logs")
    private java.util.List<Logs> logs;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribePdnsThreatLogsResponseBody(Builder builder) {
        this.logs = builder.logs;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePdnsThreatLogsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return logs
     */
    public java.util.List<Logs> getLogs() {
        return this.logs;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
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
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Logs> logs; 
        private Long pageNumber; 
        private Long pageSize; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribePdnsThreatLogsResponseBody model) {
            this.logs = model.logs;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of public DNS threat logs.</p>
         */
        public Builder logs(java.util.List<Logs> logs) {
            this.logs = logs;
            return this;
        }

        /**
         * <p>The page number of the returned results.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries that match the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>49</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribePdnsThreatLogsResponseBody build() {
            return new DescribePdnsThreatLogsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribePdnsThreatLogsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePdnsThreatLogsResponseBody</p>
     */
    public static class Logs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SourceIp")
        private String sourceIp;

        @com.aliyun.core.annotation.NameInMap("SubDomain")
        private String subDomain;

        @com.aliyun.core.annotation.NameInMap("ThreatLevel")
        private String threatLevel;

        @com.aliyun.core.annotation.NameInMap("ThreatTime")
        private String threatTime;

        @com.aliyun.core.annotation.NameInMap("ThreatType")
        private String threatType;

        private Logs(Builder builder) {
            this.sourceIp = builder.sourceIp;
            this.subDomain = builder.subDomain;
            this.threatLevel = builder.threatLevel;
            this.threatTime = builder.threatTime;
            this.threatType = builder.threatType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Logs create() {
            return builder().build();
        }

        /**
         * @return sourceIp
         */
        public String getSourceIp() {
            return this.sourceIp;
        }

        /**
         * @return subDomain
         */
        public String getSubDomain() {
            return this.subDomain;
        }

        /**
         * @return threatLevel
         */
        public String getThreatLevel() {
            return this.threatLevel;
        }

        /**
         * @return threatTime
         */
        public String getThreatTime() {
            return this.threatTime;
        }

        /**
         * @return threatType
         */
        public String getThreatType() {
            return this.threatType;
        }

        public static final class Builder {
            private String sourceIp; 
            private String subDomain; 
            private String threatLevel; 
            private String threatTime; 
            private String threatType; 

            private Builder() {
            } 

            private Builder(Logs model) {
                this.sourceIp = model.sourceIp;
                this.subDomain = model.subDomain;
                this.threatLevel = model.threatLevel;
                this.threatTime = model.threatTime;
                this.threatType = model.threatType;
            } 

            /**
             * <p>The source IP address of the threat request.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.1.1</p>
             */
            public Builder sourceIp(String sourceIp) {
                this.sourceIp = sourceIp;
                return this;
            }

            /**
             * <p>The accessed threat subdomain.</p>
             * 
             * <strong>example:</strong>
             * <p>sub.test.com</p>
             */
            public Builder subDomain(String subDomain) {
                this.subDomain = subDomain;
                return this;
            }

            /**
             * <p>The identified threat level.</p>
             * 
             * <strong>example:</strong>
             * <p>HIGH</p>
             */
            public Builder threatLevel(String threatLevel) {
                this.threatLevel = threatLevel;
                return this;
            }

            /**
             * <p>The time when the threat request occurred. The time is displayed in UTC+8. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-06-14 08:00:00</p>
             */
            public Builder threatTime(String threatTime) {
                this.threatTime = threatTime;
                return this;
            }

            /**
             * <p>The identified threat type.</p>
             * 
             * <strong>example:</strong>
             * <p>MALWARE</p>
             */
            public Builder threatType(String threatType) {
                this.threatType = threatType;
                return this;
            }

            public Logs build() {
                return new Logs(this);
            } 

        } 

    }
}
