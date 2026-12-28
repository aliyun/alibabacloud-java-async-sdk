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
 * {@link ListIntegrationPolicyCollectorJobTargetsResponseBody} extends {@link TeaModel}
 *
 * <p>ListIntegrationPolicyCollectorJobTargetsResponseBody</p>
 */
public class ListIntegrationPolicyCollectorJobTargetsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("jobs")
    private java.util.List<Jobs> jobs;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("targets")
    private java.util.List<Targets> targets;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Long totalCount;

    private ListIntegrationPolicyCollectorJobTargetsResponseBody(Builder builder) {
        this.jobs = builder.jobs;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.targets = builder.targets;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIntegrationPolicyCollectorJobTargetsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobs
     */
    public java.util.List<Jobs> getJobs() {
        return this.jobs;
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return targets
     */
    public java.util.List<Targets> getTargets() {
        return this.targets;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Jobs> jobs; 
        private Long maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<Targets> targets; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListIntegrationPolicyCollectorJobTargetsResponseBody model) {
            this.jobs = model.jobs;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.targets = model.targets;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of collection tasks. This parameter is returned when jobName is not specified.</p>
         */
        public Builder jobs(java.util.List<Jobs> jobs) {
            this.jobs = jobs;
            return this;
        }

        /**
         * <p>The maximum number of entries returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. To continue the query, pass this value as is to the nextToken request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>pagecursor0000000000000000000000000000000000000000000000000000000000000000000002</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7F4AA9E1-62D0-4C21-8B0C-3A71D0028FC5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of collection targets under the specified collection task. This parameter is returned when jobName is specified.</p>
         */
        public Builder targets(java.util.List<Targets> targets) {
            this.targets = targets;
            return this;
        }

        /**
         * <p>The total number of entries returned for the query.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBody build() {
            return new ListIntegrationPolicyCollectorJobTargetsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListIntegrationPolicyCollectorJobTargetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListIntegrationPolicyCollectorJobTargetsResponseBody</p>
     */
    public static class Jobs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("activeTargetCount")
        private Long activeTargetCount;

        @com.aliyun.core.annotation.NameInMap("downTargetCount")
        private Long downTargetCount;

        @com.aliyun.core.annotation.NameInMap("droppedTargetCount")
        private Long droppedTargetCount;

        @com.aliyun.core.annotation.NameInMap("jobName")
        private String jobName;

        @com.aliyun.core.annotation.NameInMap("lastScrapeDuration")
        private Double lastScrapeDuration;

        @com.aliyun.core.annotation.NameInMap("lastScrapeSeries")
        private Long lastScrapeSeries;

        @com.aliyun.core.annotation.NameInMap("lastScrapeTime")
        private String lastScrapeTime;

        @com.aliyun.core.annotation.NameInMap("unknownTargetCount")
        private Long unknownTargetCount;

        @com.aliyun.core.annotation.NameInMap("upTargetCount")
        private Long upTargetCount;

        private Jobs(Builder builder) {
            this.activeTargetCount = builder.activeTargetCount;
            this.downTargetCount = builder.downTargetCount;
            this.droppedTargetCount = builder.droppedTargetCount;
            this.jobName = builder.jobName;
            this.lastScrapeDuration = builder.lastScrapeDuration;
            this.lastScrapeSeries = builder.lastScrapeSeries;
            this.lastScrapeTime = builder.lastScrapeTime;
            this.unknownTargetCount = builder.unknownTargetCount;
            this.upTargetCount = builder.upTargetCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Jobs create() {
            return builder().build();
        }

        /**
         * @return activeTargetCount
         */
        public Long getActiveTargetCount() {
            return this.activeTargetCount;
        }

        /**
         * @return downTargetCount
         */
        public Long getDownTargetCount() {
            return this.downTargetCount;
        }

        /**
         * @return droppedTargetCount
         */
        public Long getDroppedTargetCount() {
            return this.droppedTargetCount;
        }

        /**
         * @return jobName
         */
        public String getJobName() {
            return this.jobName;
        }

        /**
         * @return lastScrapeDuration
         */
        public Double getLastScrapeDuration() {
            return this.lastScrapeDuration;
        }

        /**
         * @return lastScrapeSeries
         */
        public Long getLastScrapeSeries() {
            return this.lastScrapeSeries;
        }

        /**
         * @return lastScrapeTime
         */
        public String getLastScrapeTime() {
            return this.lastScrapeTime;
        }

        /**
         * @return unknownTargetCount
         */
        public Long getUnknownTargetCount() {
            return this.unknownTargetCount;
        }

        /**
         * @return upTargetCount
         */
        public Long getUpTargetCount() {
            return this.upTargetCount;
        }

        public static final class Builder {
            private Long activeTargetCount; 
            private Long downTargetCount; 
            private Long droppedTargetCount; 
            private String jobName; 
            private Double lastScrapeDuration; 
            private Long lastScrapeSeries; 
            private String lastScrapeTime; 
            private Long unknownTargetCount; 
            private Long upTargetCount; 

            private Builder() {
            } 

            private Builder(Jobs model) {
                this.activeTargetCount = model.activeTargetCount;
                this.downTargetCount = model.downTargetCount;
                this.droppedTargetCount = model.droppedTargetCount;
                this.jobName = model.jobName;
                this.lastScrapeDuration = model.lastScrapeDuration;
                this.lastScrapeSeries = model.lastScrapeSeries;
                this.lastScrapeTime = model.lastScrapeTime;
                this.unknownTargetCount = model.unknownTargetCount;
                this.upTargetCount = model.upTargetCount;
            } 

            /**
             * <p>The number of active targets.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder activeTargetCount(Long activeTargetCount) {
                this.activeTargetCount = activeTargetCount;
                return this;
            }

            /**
             * <p>The number of down targets.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder downTargetCount(Long downTargetCount) {
                this.downTargetCount = downTargetCount;
                return this;
            }

            /**
             * <p>The number of dropped targets.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder droppedTargetCount(Long droppedTargetCount) {
                this.droppedTargetCount = droppedTargetCount;
                return this;
            }

            /**
             * <p>The job name.</p>
             * 
             * <strong>example:</strong>
             * <p>prometheus</p>
             */
            public Builder jobName(String jobName) {
                this.jobName = jobName;
                return this;
            }

            /**
             * <p>The duration of the last scrape.</p>
             * 
             * <strong>example:</strong>
             * <p>0.12345678</p>
             */
            public Builder lastScrapeDuration(Double lastScrapeDuration) {
                this.lastScrapeDuration = lastScrapeDuration;
                return this;
            }

            /**
             * <p>The number of time series collected in the last scrape.</p>
             * 
             * <strong>example:</strong>
             * <p>960</p>
             */
            public Builder lastScrapeSeries(Long lastScrapeSeries) {
                this.lastScrapeSeries = lastScrapeSeries;
                return this;
            }

            /**
             * <p>The time of the last scrape for the collection task.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-14T08:30:00.123456789Z</p>
             */
            public Builder lastScrapeTime(String lastScrapeTime) {
                this.lastScrapeTime = lastScrapeTime;
                return this;
            }

            /**
             * <p>The number of targets whose collection state is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder unknownTargetCount(Long unknownTargetCount) {
                this.unknownTargetCount = unknownTargetCount;
                return this;
            }

            /**
             * <p>The number of targets whose collection state is up.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder upTargetCount(Long upTargetCount) {
                this.upTargetCount = upTargetCount;
                return this;
            }

            public Jobs build() {
                return new Jobs(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIntegrationPolicyCollectorJobTargetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListIntegrationPolicyCollectorJobTargetsResponseBody</p>
     */
    public static class Targets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("discoveredLabels")
        private java.util.Map<String, String> discoveredLabels;

        @com.aliyun.core.annotation.NameInMap("globalUrl")
        private String globalUrl;

        @com.aliyun.core.annotation.NameInMap("health")
        private String health;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, String> labels;

        @com.aliyun.core.annotation.NameInMap("lastError")
        private String lastError;

        @com.aliyun.core.annotation.NameInMap("lastScrape")
        private String lastScrape;

        @com.aliyun.core.annotation.NameInMap("lastScrapeDuration")
        private Double lastScrapeDuration;

        @com.aliyun.core.annotation.NameInMap("lastScrapeSeries")
        private Long lastScrapeSeries;

        @com.aliyun.core.annotation.NameInMap("scrapePool")
        private String scrapePool;

        @com.aliyun.core.annotation.NameInMap("scrapeUrl")
        private String scrapeUrl;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        private Targets(Builder builder) {
            this.discoveredLabels = builder.discoveredLabels;
            this.globalUrl = builder.globalUrl;
            this.health = builder.health;
            this.labels = builder.labels;
            this.lastError = builder.lastError;
            this.lastScrape = builder.lastScrape;
            this.lastScrapeDuration = builder.lastScrapeDuration;
            this.lastScrapeSeries = builder.lastScrapeSeries;
            this.scrapePool = builder.scrapePool;
            this.scrapeUrl = builder.scrapeUrl;
            this.state = builder.state;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Targets create() {
            return builder().build();
        }

        /**
         * @return discoveredLabels
         */
        public java.util.Map<String, String> getDiscoveredLabels() {
            return this.discoveredLabels;
        }

        /**
         * @return globalUrl
         */
        public String getGlobalUrl() {
            return this.globalUrl;
        }

        /**
         * @return health
         */
        public String getHealth() {
            return this.health;
        }

        /**
         * @return labels
         */
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        /**
         * @return lastError
         */
        public String getLastError() {
            return this.lastError;
        }

        /**
         * @return lastScrape
         */
        public String getLastScrape() {
            return this.lastScrape;
        }

        /**
         * @return lastScrapeDuration
         */
        public Double getLastScrapeDuration() {
            return this.lastScrapeDuration;
        }

        /**
         * @return lastScrapeSeries
         */
        public Long getLastScrapeSeries() {
            return this.lastScrapeSeries;
        }

        /**
         * @return scrapePool
         */
        public String getScrapePool() {
            return this.scrapePool;
        }

        /**
         * @return scrapeUrl
         */
        public String getScrapeUrl() {
            return this.scrapeUrl;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        public static final class Builder {
            private java.util.Map<String, String> discoveredLabels; 
            private String globalUrl; 
            private String health; 
            private java.util.Map<String, String> labels; 
            private String lastError; 
            private String lastScrape; 
            private Double lastScrapeDuration; 
            private Long lastScrapeSeries; 
            private String scrapePool; 
            private String scrapeUrl; 
            private String state; 

            private Builder() {
            } 

            private Builder(Targets model) {
                this.discoveredLabels = model.discoveredLabels;
                this.globalUrl = model.globalUrl;
                this.health = model.health;
                this.labels = model.labels;
                this.lastError = model.lastError;
                this.lastScrape = model.lastScrape;
                this.lastScrapeDuration = model.lastScrapeDuration;
                this.lastScrapeSeries = model.lastScrapeSeries;
                this.scrapePool = model.scrapePool;
                this.scrapeUrl = model.scrapeUrl;
                this.state = model.state;
            } 

            /**
             * <p>The service discovery labels.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;<strong>address</strong>&quot;:&quot;127.0.0.1:9090&quot;,&quot;job&quot;:&quot;prometheus&quot;}</p>
             */
            public Builder discoveredLabels(java.util.Map<String, String> discoveredLabels) {
                this.discoveredLabels = discoveredLabels;
                return this;
            }

            /**
             * <p>The global metrics URL used to access the collection target.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://prometheus.example.com:9090/metrics">http://prometheus.example.com:9090/metrics</a></p>
             */
            public Builder globalUrl(String globalUrl) {
                this.globalUrl = globalUrl;
                return this;
            }

            /**
             * <p>The health status of the collection target.</p>
             * 
             * <strong>example:</strong>
             * <p>down</p>
             */
            public Builder health(String health) {
                this.health = health;
                return this;
            }

            /**
             * <p>The labels of the collection target after relabeling. The key is the label name and the value is the label content.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;instance&quot;:&quot;127.0.0.1:9090&quot;,&quot;job&quot;:&quot;prometheus&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The error message of the last scrape for the target.</p>
             * 
             * <strong>example:</strong>
             * <p>server returned HTTP status 503 Service Unavailable</p>
             */
            public Builder lastError(String lastError) {
                this.lastError = lastError;
                return this;
            }

            /**
             * <p>The time of the last scrape for the target.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-14T08:30:00.123456789Z</p>
             */
            public Builder lastScrape(String lastScrape) {
                this.lastScrape = lastScrape;
                return this;
            }

            /**
             * <p>The duration of the last metrics scrape for the target.</p>
             * 
             * <strong>example:</strong>
             * <p>0.234567891</p>
             */
            public Builder lastScrapeDuration(Double lastScrapeDuration) {
                this.lastScrapeDuration = lastScrapeDuration;
                return this;
            }

            /**
             * <p>The number of time series obtained in the last scrape for the target.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder lastScrapeSeries(Long lastScrapeSeries) {
                this.lastScrapeSeries = lastScrapeSeries;
                return this;
            }

            /**
             * <p>The name of the scrape pool to which the collection target belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>prometheus</p>
             */
            public Builder scrapePool(String scrapePool) {
                this.scrapePool = scrapePool;
                return this;
            }

            /**
             * <p>The URL used by the collector to read metrics from the target.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://127.0.0.1:9090/metrics">http://127.0.0.1:9090/metrics</a></p>
             */
            public Builder scrapeUrl(String scrapeUrl) {
                this.scrapeUrl = scrapeUrl;
                return this;
            }

            /**
             * <p>The category of the collection target. A value of active indicates an active target, and a value of dropped indicates a dropped target.</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            public Targets build() {
                return new Targets(this);
            } 

        } 

    }
}
