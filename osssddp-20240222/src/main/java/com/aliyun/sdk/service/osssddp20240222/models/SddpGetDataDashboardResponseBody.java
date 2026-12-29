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
 * {@link SddpGetDataDashboardResponseBody} extends {@link TeaModel}
 *
 * <p>SddpGetDataDashboardResponseBody</p>
 */
public class SddpGetDataDashboardResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Content")
    private java.util.List<Content> content;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SyncStatus")
    private String syncStatus;

    private SddpGetDataDashboardResponseBody(Builder builder) {
        this.content = builder.content;
        this.requestId = builder.requestId;
        this.syncStatus = builder.syncStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpGetDataDashboardResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public java.util.List<Content> getContent() {
        return this.content;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return syncStatus
     */
    public String getSyncStatus() {
        return this.syncStatus;
    }

    public static final class Builder {
        private java.util.List<Content> content; 
        private String requestId; 
        private String syncStatus; 

        private Builder() {
        } 

        private Builder(SddpGetDataDashboardResponseBody model) {
            this.content = model.content;
            this.requestId = model.requestId;
            this.syncStatus = model.syncStatus;
        } 

        /**
         * <p>The list of dashboard data items. Each item is identified by ItemKey, and Content contains the corresponding JSON string.</p>
         */
        public Builder content(java.util.List<Content> content) {
            this.content = content;
            return this;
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
         * <p>The status of the asynchronous query. Processing indicates that the query is in progress. Completed indicates that the results are ready.</p>
         * 
         * <strong>example:</strong>
         * <p>Completed</p>
         */
        public Builder syncStatus(String syncStatus) {
            this.syncStatus = syncStatus;
            return this;
        }

        public SddpGetDataDashboardResponseBody build() {
            return new SddpGetDataDashboardResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpGetDataDashboardResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetDataDashboardResponseBody</p>
     */
    public static class Content extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("ItemKey")
        private String itemKey;

        private Content(Builder builder) {
            this.content = builder.content;
            this.itemKey = builder.itemKey;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Content create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return itemKey
         */
        public String getItemKey() {
            return this.itemKey;
        }

        public static final class Builder {
            private String content; 
            private String itemKey; 

            private Builder() {
            } 

            private Builder(Content model) {
                this.content = model.content;
                this.itemKey = model.itemKey;
            } 

            /**
             * <p>The JSON string of the dashboard item. After parsing, use the ItemKey of the same record to select the following structures.</p>
             * <table>
             * <thead>
             * <tr>
             * <th>ItemKey</th>
             * <th>Parsed structure and fields</th>
             * </tr>
             * </thead>
             * <tbody><tr>
             * <td><code>assetCount</code></td>
             * <td>object. The root key is oss. oss.totalCount and oss.sensitiveCount represent the number of objects. oss.riskCountList is an array of risk levels containing id, name, and count. oss.tagCountList is an array of model tags containing id and count.</td>
             * </tr>
             * <tr>
             * <td><code>assetTopRule</code></td>
             * <td>array. The id of each element is the rule ID, name is the rule name, and count is the number of hits.</td>
             * </tr>
             * <tr>
             * <td><code>assetTopSensitiveRule</code></td>
             * <td>array. The elements are the same as assetTopRule, but the scope is sensitive rules.</td>
             * </tr>
             * <tr>
             * <td><code>assetTopFileCategory</code></td>
             * <td>array. The id of each element is the file category code, name is the category name, and count is the number of objects in the category.</td>
             * </tr>
             * <tr>
             * <td><code>assetCountTrend</code></td>
             * <td>array. The date of each element is the UNIX timestamp in milliseconds corresponding to 00:00:00 UTC+8 on the current day. value.totalCount and value.sensitiveCount are the number of objects and the number of sensitive objects, respectively.</td>
             * </tr>
             * <tr>
             * <td><code>usageStatistics</code></td>
             * <td>object. The root key available is a boolean. If it is true, the dates and usage for the current month and the previous full month are also returned. <code>current</code> and <code>previous</code> contain the number of text recognition bytes textDetectSize, the number of AI text calls aiTextUsed, and the number of AI image calls aiImageUsed.</td>
             * </tr>
             * </tbody></table>
             * <p><strong>assetCount</strong></p>
             * <pre><code class="language-json">{
             *   &quot;oss&quot;: {
             *     &quot;totalCount&quot;: 30,
             *     &quot;sensitiveCount&quot;: 8,
             *     &quot;riskCountList&quot;: [
             *       {
             *         &quot;id&quot;: 3,
             *         &quot;name&quot;: &quot;S2&quot;,
             *         &quot;count&quot;: 8
             *       }
             *     ],
             *     &quot;tagCountList&quot;: [
             *       {
             *         &quot;id&quot;: 101,
             *         &quot;count&quot;: 8
             *       }
             *     ]
             *   }
             * }
             * </code></pre>
             * <p><strong>assetTopRule and assetTopSensitiveRule</strong></p>
             * <pre><code class="language-json">[
             *   {
             *     &quot;id&quot;: 2601,
             *     &quot;name&quot;: &quot;Email address&quot;,
             *     &quot;count&quot;: 42
             *   }
             * ]
             * </code></pre>
             * <p><strong>assetTopFileCategory</strong></p>
             * <pre><code class="language-json">[
             *   {
             *     &quot;id&quot;: 3,
             *     &quot;name&quot;: &quot;PDF&quot;,
             *     &quot;count&quot;: 12
             *   }
             * ]
             * </code></pre>
             * <p><strong>assetCountTrend</strong></p>
             * <pre><code class="language-json">[
             *   {
             *     &quot;date&quot;: 1797523200000,
             *     &quot;value&quot;: {
             *       &quot;totalCount&quot;: 30,
             *       &quot;sensitiveCount&quot;: 8
             *     }
             *   }
             * ]
             * </code></pre>
             * <p><strong>usageStatistics</strong></p>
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
             * <td>Specifies whether usage data is obtained. If the value is false, only this flag is returned. You can query again later.</td>
             * </tr>
             * <tr>
             * <td><code>currentStartDate</code> and <code>currentEndDate</code></td>
             * <td>string</td>
             * <td>The first day of the current month and the day of the query.</td>
             * </tr>
             * <tr>
             * <td><code>previousStartDate</code> and <code>previousEndDate</code></td>
             * <td>string</td>
             * <td>The first and last dates of the previous full calendar month.</td>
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
             * <td>The AI text recognition usage, in API calls.</td>
             * </tr>
             * <tr>
             * <td><code>current.aiImageUsed</code> and <code>previous.aiImageUsed</code></td>
             * <td>integer</td>
             * <td>The AI image recognition usage, in API calls.</td>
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
             * <p>{&quot;oss&quot;:{&quot;totalCount&quot;:30,&quot;sensitiveCount&quot;:8,&quot;riskCountList&quot;:[{&quot;id&quot;:3,&quot;name&quot;:&quot;S2&quot;,&quot;count&quot;:8}],&quot;tagCountList&quot;:[{&quot;id&quot;:101,&quot;count&quot;:8}]}}</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The identifier of the dashboard data item. Select the parsing method for Content based on this field.</p>
             * <ul>
             * <li><code>assetCount</code>: Displays the total number of objects, the number of sensitive objects, risk distribution, and tag distribution.</li>
             * <li><code>assetTopRule</code>: Displays the most frequently matched recognition rules.</li>
             * <li><code>assetTopSensitiveRule</code>: Displays the most frequently matched sensitive rules.</li>
             * <li><code>assetTopFileCategory</code>: Displays the file categories with the most objects.</li>
             * <li><code>assetCountTrend</code>: Displays the trends of the total number of objects and the number of sensitive objects.</li>
             * <li><code>usageStatistics</code>: Compares the cumulative recognition usage of the current month with that of the previous full calendar month.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>assetCount</p>
             */
            public Builder itemKey(String itemKey) {
                this.itemKey = itemKey;
                return this;
            }

            public Content build() {
                return new Content(this);
            } 

        } 

    }
}
