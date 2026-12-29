// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpGetBucketStatisticsResponseBody} extends {@link TeaModel}
 *
 * <p>SddpGetBucketStatisticsResponseBody</p>
 */
public class SddpGetBucketStatisticsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RuleList")
    private java.util.List<RuleList> ruleList;

    @com.aliyun.core.annotation.NameInMap("Stat")
    private Stat stat;

    @com.aliyun.core.annotation.NameInMap("SyncStatus")
    private String syncStatus;

    @com.aliyun.core.annotation.NameInMap("UsageStatistics")
    private String usageStatistics;

    private SddpGetBucketStatisticsResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.ruleList = builder.ruleList;
        this.stat = builder.stat;
        this.syncStatus = builder.syncStatus;
        this.usageStatistics = builder.usageStatistics;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpGetBucketStatisticsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return ruleList
     */
    public java.util.List<RuleList> getRuleList() {
        return this.ruleList;
    }

    /**
     * @return stat
     */
    public Stat getStat() {
        return this.stat;
    }

    /**
     * @return syncStatus
     */
    public String getSyncStatus() {
        return this.syncStatus;
    }

    /**
     * @return usageStatistics
     */
    public String getUsageStatistics() {
        return this.usageStatistics;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<RuleList> ruleList; 
        private Stat stat; 
        private String syncStatus; 
        private String usageStatistics; 

        private Builder() {
        } 

        private Builder(SddpGetBucketStatisticsResponseBody model) {
            this.requestId = model.requestId;
            this.ruleList = model.ruleList;
            this.stat = model.stat;
            this.syncStatus = model.syncStatus;
            this.usageStatistics = model.usageStatistics;
        } 

        /**
         * <p>The unique identifier of the request, which can be used to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The top five recognition rules sorted in descending order of the total number of hits.</p>
         */
        public Builder ruleList(java.util.List<RuleList> ruleList) {
            this.ruleList = ruleList;
            return this;
        }

        /**
         * <p>The number of objects in the bucket, counted by model tags and sensitive data recognition results.</p>
         */
        public Builder stat(Stat stat) {
            this.stat = stat;
            return this;
        }

        /**
         * <p>The status of the asynchronous query. Processing indicates that the query is in progress, and Completed indicates that the results are ready.</p>
         * 
         * <strong>example:</strong>
         * <p>Completed</p>
         */
        public Builder syncStatus(String syncStatus) {
            this.syncStatus = syncStatus;
            return this;
        }

        /**
         * <p>The OSS recognition usage of the bucket, returned as a JSON object string. You can use it to compare the cumulative usage of the current month with that of the previous full calendar month.</p>
         * <table>
         * <thead>
         * <tr>
         * <th>Key</th>
         * <th>JSON type</th>
         * <th>Description</th>
         * </tr>
         * </thead>
         * <tbody><tr>
         * <td><code>available</code></td>
         * <td>boolean</td>
         * <td>Specifies whether the usage data is obtained. If the value is false, only this flag is returned. You can query the data later.</td>
         * </tr>
         * <tr>
         * <td><code>currentStartDate</code> and <code>currentEndDate</code></td>
         * <td>string</td>
         * <td>The first day of the current month and the day of the query.</td>
         * </tr>
         * <tr>
         * <td><code>previousStartDate</code> and <code>previousEndDate</code></td>
         * <td>string</td>
         * <td>The first and last days of the previous full calendar month.</td>
         * </tr>
         * <tr>
         * <td><code>current</code> and <code>previous</code></td>
         * <td>object</td>
         * <td>The cumulative usage of the current month and the usage of the previous full month.</td>
         * </tr>
         * <tr>
         * <td><code>current.textDetectSize</code> and <code>previous.textDetectSize</code></td>
         * <td>integer</td>
         * <td>The amount of data for text recognition, in bytes.</td>
         * </tr>
         * <tr>
         * <td><code>current.aiTextUsed</code> and <code>previous.aiTextUsed</code></td>
         * <td>integer</td>
         * <td>The AI text recognition usage, in the number of calls.</td>
         * </tr>
         * <tr>
         * <td><code>current.aiImageUsed</code> and <code>previous.aiImageUsed</code></td>
         * <td>integer</td>
         * <td>The AI image recognition usage, in the number of calls.</td>
         * </tr>
         * </tbody></table>
         * <p>The four date fields use the <code>YYYY-MM-DD</code> format in UTC+8. The following example shows the response when available is true.</p>
         * <pre><code class="language-json">{
         *   &quot;available&quot;: true,
         *   &quot;currentStartDate&quot;: &quot;2026-12-01&quot;,
         *   &quot;currentEndDate&quot;: &quot;2026-12-18&quot;,
         *   &quot;previousStartDate&quot;: &quot;2026-11-01&quot;,
         *   &quot;previousEndDate&quot;: &quot;2026-11-30&quot;,
         *   &quot;current&quot;: {
         *     &quot;textDetectSize&quot;: 1048576,
         *     &quot;aiTextUsed&quot;: 12,
         *     &quot;aiImageUsed&quot;: 3
         *   },
         *   &quot;previous&quot;: {
         *     &quot;textDetectSize&quot;: 2097152,
         *     &quot;aiTextUsed&quot;: 28,
         *     &quot;aiImageUsed&quot;: 7
         *   }
         * }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{&quot;available&quot;:true,&quot;currentStartDate&quot;:&quot;2026-12-01&quot;,&quot;currentEndDate&quot;:&quot;2026-12-18&quot;,&quot;previousStartDate&quot;:&quot;2026-11-01&quot;,&quot;previousEndDate&quot;:&quot;2026-11-30&quot;,&quot;current&quot;:{&quot;textDetectSize&quot;:1048576,&quot;aiTextUsed&quot;:12,&quot;aiImageUsed&quot;:3},&quot;previous&quot;:{&quot;textDetectSize&quot;:2097152,&quot;aiTextUsed&quot;:28,&quot;aiImageUsed&quot;:7}}</p>
         */
        public Builder usageStatistics(String usageStatistics) {
            this.usageStatistics = usageStatistics;
            return this;
        }

        public SddpGetBucketStatisticsResponseBody build() {
            return new SddpGetBucketStatisticsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpGetBucketStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetBucketStatisticsResponseBody</p>
     */
    public static class RuleList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private RuleList(Builder builder) {
            this.count = builder.count;
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long count; 
            private Long id; 
            private String name; 

            private Builder() {
            } 

            private Builder(RuleList model) {
                this.count = model.count;
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The total number of hits of the rule across all recognized objects in the bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>42</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The ID of the recognition rule.</p>
             * 
             * <strong>example:</strong>
             * <p>2601</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the recognition rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Email address</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public RuleList build() {
                return new RuleList(this);
            } 

        } 

    }
    /**
     * 
     * {@link SddpGetBucketStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetBucketStatisticsResponseBody</p>
     */
    public static class ModelTagStat extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private ModelTagStat(Builder builder) {
            this.count = builder.count;
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelTagStat create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long count; 
            private Long id; 
            private String name; 

            private Builder() {
            } 

            private Builder(ModelTagStat model) {
                this.count = model.count;
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The number of distinct objects that hit the tag.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The ID of the model tag.</p>
             * 
             * <strong>example:</strong>
             * <p>101</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the model tag. Available only when the name is included in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>Sensitive data</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ModelTagStat build() {
                return new ModelTagStat(this);
            } 

        } 

    }
    /**
     * 
     * {@link SddpGetBucketStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetBucketStatisticsResponseBody</p>
     */
    public static class SensitiveIdentifyStat extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentifiedCount")
        private Long identifiedCount;

        @com.aliyun.core.annotation.NameInMap("SensitiveCount")
        private Long sensitiveCount;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        private SensitiveIdentifyStat(Builder builder) {
            this.identifiedCount = builder.identifiedCount;
            this.sensitiveCount = builder.sensitiveCount;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SensitiveIdentifyStat create() {
            return builder().build();
        }

        /**
         * @return identifiedCount
         */
        public Long getIdentifiedCount() {
            return this.identifiedCount;
        }

        /**
         * @return sensitiveCount
         */
        public Long getSensitiveCount() {
            return this.sensitiveCount;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Long identifiedCount; 
            private Long sensitiveCount; 
            private Long total; 

            private Builder() {
            } 

            private Builder(SensitiveIdentifyStat model) {
                this.identifiedCount = model.identifiedCount;
                this.sensitiveCount = model.sensitiveCount;
                this.total = model.total;
            } 

            /**
             * <p>The number of recognized objects included in the statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder identifiedCount(Long identifiedCount) {
                this.identifiedCount = identifiedCount;
                return this;
            }

            /**
             * <p>The number of objects that hit at least one piece of sensitive data.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder sensitiveCount(Long sensitiveCount) {
                this.sensitiveCount = sensitiveCount;
                return this;
            }

            /**
             * <p>The total number of objects included in the recognition result statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public SensitiveIdentifyStat build() {
                return new SensitiveIdentifyStat(this);
            } 

        } 

    }
    /**
     * 
     * {@link SddpGetBucketStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetBucketStatisticsResponseBody</p>
     */
    public static class Stat extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ModelTagStat")
        private java.util.List<ModelTagStat> modelTagStat;

        @com.aliyun.core.annotation.NameInMap("SensitiveIdentifyStat")
        private SensitiveIdentifyStat sensitiveIdentifyStat;

        private Stat(Builder builder) {
            this.modelTagStat = builder.modelTagStat;
            this.sensitiveIdentifyStat = builder.sensitiveIdentifyStat;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Stat create() {
            return builder().build();
        }

        /**
         * @return modelTagStat
         */
        public java.util.List<ModelTagStat> getModelTagStat() {
            return this.modelTagStat;
        }

        /**
         * @return sensitiveIdentifyStat
         */
        public SensitiveIdentifyStat getSensitiveIdentifyStat() {
            return this.sensitiveIdentifyStat;
        }

        public static final class Builder {
            private java.util.List<ModelTagStat> modelTagStat; 
            private SensitiveIdentifyStat sensitiveIdentifyStat; 

            private Builder() {
            } 

            private Builder(Stat model) {
                this.modelTagStat = model.modelTagStat;
                this.sensitiveIdentifyStat = model.sensitiveIdentifyStat;
            } 

            /**
             * <p>The tag statistics of objects by model label. A single object can hit multiple labels.</p>
             */
            public Builder modelTagStat(java.util.List<ModelTagStat> modelTagStat) {
                this.modelTagStat = modelTagStat;
                return this;
            }

            /**
             * <p>The number of recognized objects and sensitive objects in the bucket.</p>
             */
            public Builder sensitiveIdentifyStat(SensitiveIdentifyStat sensitiveIdentifyStat) {
                this.sensitiveIdentifyStat = sensitiveIdentifyStat;
                return this;
            }

            public Stat build() {
                return new Stat(this);
            } 

        } 

    }
}
