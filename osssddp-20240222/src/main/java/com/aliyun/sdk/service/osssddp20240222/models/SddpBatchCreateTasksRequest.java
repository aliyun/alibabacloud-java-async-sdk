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
 * {@link SddpBatchCreateTasksRequest} extends {@link RequestModel}
 *
 * <p>SddpBatchCreateTasksRequest</p>
 */
public class SddpBatchCreateTasksRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketList")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Concurrency")
    private Integer concurrency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncrementScan")
    private Boolean incrementScan;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstantlyScan")
    private Boolean instantlyScan;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScanPeriodConfig")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scanPeriodConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnStructIdentifyRange")
    @com.aliyun.core.annotation.Validation(required = true)
    private String unStructIdentifyRange;

    private SddpBatchCreateTasksRequest(Builder builder) {
        super(builder);
        this.bucketList = builder.bucketList;
        this.bucketRegionId = builder.bucketRegionId;
        this.concurrency = builder.concurrency;
        this.incrementScan = builder.incrementScan;
        this.instantlyScan = builder.instantlyScan;
        this.lang = builder.lang;
        this.scanPeriodConfig = builder.scanPeriodConfig;
        this.unStructIdentifyRange = builder.unStructIdentifyRange;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpBatchCreateTasksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bucketList
     */
    public String getBucketList() {
        return this.bucketList;
    }

    /**
     * @return bucketRegionId
     */
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    /**
     * @return concurrency
     */
    public Integer getConcurrency() {
        return this.concurrency;
    }

    /**
     * @return incrementScan
     */
    public Boolean getIncrementScan() {
        return this.incrementScan;
    }

    /**
     * @return instantlyScan
     */
    public Boolean getInstantlyScan() {
        return this.instantlyScan;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return scanPeriodConfig
     */
    public String getScanPeriodConfig() {
        return this.scanPeriodConfig;
    }

    /**
     * @return unStructIdentifyRange
     */
    public String getUnStructIdentifyRange() {
        return this.unStructIdentifyRange;
    }

    public static final class Builder extends Request.Builder<SddpBatchCreateTasksRequest, Builder> {
        private String bucketList; 
        private String bucketRegionId; 
        private Integer concurrency; 
        private Boolean incrementScan; 
        private Boolean instantlyScan; 
        private String lang; 
        private String scanPeriodConfig; 
        private String unStructIdentifyRange; 

        private Builder() {
            super();
        } 

        private Builder(SddpBatchCreateTasksRequest request) {
            super(request);
            this.bucketList = request.bucketList;
            this.bucketRegionId = request.bucketRegionId;
            this.concurrency = request.concurrency;
            this.incrementScan = request.incrementScan;
            this.instantlyScan = request.instantlyScan;
            this.lang = request.lang;
            this.scanPeriodConfig = request.scanPeriodConfig;
            this.unStructIdentifyRange = request.unStructIdentifyRange;
        } 

        /**
         * <p>The list of bucket names, separated by commas. The names must be unique, and all buckets must be located in the region specified by BucketRegionId.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive,example-logs</p>
         */
        public Builder bucketList(String bucketList) {
            this.putQueryParameter("BucketList", bucketList);
            this.bucketList = bucketList;
            return this;
        }

        /**
         * <p>The region ID of the OSS region to which the buckets belong. Specify this region when you call the operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder bucketRegionId(String bucketRegionId) {
            this.putQueryParameter("BucketRegionId", bucketRegionId);
            this.bucketRegionId = bucketRegionId;
            return this;
        }

        /**
         * <p>The number of concurrent scans. The value must be a positive integer. Default value: 4.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder concurrency(Integer concurrency) {
            this.putQueryParameter("Concurrency", concurrency);
            this.concurrency = concurrency;
            return this;
        }

        /**
         * <p>Specifies whether to scan based on the incremental window. Set to true if the periodic task only needs to check newly added or modified objects within the window. Set to false or omit this parameter if you want to scan the configured scope in each round. The sampling and directory depth configurations in UnStructIdentifyRange still apply.</p>
         */
        public Builder incrementScan(Boolean incrementScan) {
            this.putQueryParameter("IncrementScan", incrementScan);
            this.incrementScan = incrementScan;
            return this;
        }

        /**
         * <p>Specifies whether to start the first scan as soon as possible. Set to true if you are enabling recognition for the first time and want to obtain results as soon as possible. Set to false or omit this parameter if you want to start at the scheduled time.</p>
         */
        public Builder instantlyScan(Boolean instantlyScan) {
            this.putQueryParameter("InstantlyScan", instantlyScan);
            this.instantlyScan = instantlyScan;
            return this;
        }

        /**
         * <p>The language of the localizable text in the response. Common values are zh_cn (Simplified Chinese) and en_us (English).</p>
         * 
         * <strong>example:</strong>
         * <p>zh_cn</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The periodic scheduling configuration. Specify a serialized JSON object string when you call the operation.</p>
         * <table>
         * <thead>
         * <tr>
         * <th>Key</th>
         * <th>JSON type</th>
         * <th>Required</th>
         * <th>Description</th>
         * </tr>
         * </thead>
         * <tbody><tr>
         * <td><code>intervalType</code></td>
         * <td>string</td>
         * <td>Yes</td>
         * <td>The scheduling interval. Valid values: <code>EveryDay</code>, <code>EveryWeek</code>, and <code>EveryMonth</code>.</td>
         * </tr>
         * <tr>
         * <td><code>runHour</code></td>
         * <td>integer</td>
         * <td>Yes</td>
         * <td>The hour of the scheduled execution, ranging from 0 to 23.</td>
         * </tr>
         * <tr>
         * <td><code>runMinute</code></td>
         * <td>integer</td>
         * <td>Yes</td>
         * <td>The minute of the scheduled execution, ranging from 0 to 59.</td>
         * </tr>
         * <tr>
         * <td><code>intervalDate</code></td>
         * <td>string</td>
         * <td>Required for weekly or monthly scheduling</td>
         * <td>The day within the interval. Specify a numeric string, such as <code>&quot;1&quot;</code>. This parameter can be omitted for daily scheduling.</td>
         * </tr>
         * </tbody></table>
         * <ul>
         * <li><code>EveryDay</code>: Schedules the task at the specified time every day. This is suitable for buckets with high-frequency updates. You can omit intervalDate.</li>
         * <li><code>EveryWeek</code>: Schedules the task on the selected days of the week. This is suitable for weekly aggregated objects. The value of intervalDate ranges from 1 to 7, which correspond to Monday to Sunday.</li>
         * <li><code>EveryMonth</code>: Schedules the task on the selected days of the month. This is suitable for monthly archiving. The value of intervalDate ranges from 1 to 28.</li>
         * </ul>
         * <p>For example, to schedule the task at 02:00 every Monday:</p>
         * <pre><code class="language-json">{
         *   &quot;intervalType&quot;: &quot;EveryWeek&quot;,
         *   &quot;intervalDate&quot;: &quot;1&quot;,
         *   &quot;runHour&quot;: 2,
         *   &quot;runMinute&quot;: 0
         * }
         * </code></pre>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;intervalType&quot;:&quot;EveryDay&quot;,&quot;runHour&quot;:2,&quot;runMinute&quot;:0}</p>
         */
        public Builder scanPeriodConfig(String scanPeriodConfig) {
            this.putQueryParameter("ScanPeriodConfig", scanPeriodConfig);
            this.scanPeriodConfig = scanPeriodConfig;
            return this;
        }

        /**
         * <p>The scan scope. Specify a serialized JSON object string when you call the operation. The bucket names and their order in bucketList must exactly match those in BucketList. All buckets share the same scope and sampling configuration.</p>
         * <table>
         * <thead>
         * <tr>
         * <th>Key</th>
         * <th>JSON type</th>
         * <th>Required</th>
         * <th>Description</th>
         * </tr>
         * </thead>
         * <tbody><tr>
         * <td><code>type</code></td>
         * <td>integer</td>
         * <td>Yes</td>
         * <td>The scope type. A value of <code>0</code> specifies the entire bucket, which is suitable for unified recognition by bucket. A value of <code>1</code> specifies objects based on include and exclude, which is suitable for limiting business directories or excluding archive directories.</td>
         * </tr>
         * <tr>
         * <td><code>bucketList</code></td>
         * <td>string[]</td>
         * <td>Yes</td>
         * <td>The list of bucket names to scan.</td>
         * </tr>
         * <tr>
         * <td><code>include</code></td>
         * <td>object</td>
         * <td>No</td>
         * <td>Optional when <code>type=1</code>. Retains only objects that meet the configured inclusion conditions. If omitted, the inclusion scope is not limited.</td>
         * </tr>
         * <tr>
         * <td><code>exclude</code></td>
         * <td>object</td>
         * <td>No</td>
         * <td>Optional when <code>type=1</code>. Excludes objects that match any configured exclusion conditions. If omitted, no objects are excluded.</td>
         * </tr>
         * <tr>
         * <td><code>sampleRate</code></td>
         * <td>integer</td>
         * <td>No</td>
         * <td>The denominator of the sampling ratio. Valid values: <code>10</code>, <code>100</code>, <code>1000</code>, and <code>10000</code>, which correspond to sampling ratios of 1/10, 1/100, 1/1000, and 1/10000. If omitted, a full scan is performed.</td>
         * </tr>
         * <tr>
         * <td><code>depth</code></td>
         * <td>integer</td>
         * <td>No</td>
         * <td>The maximum scan depth, ranging from 1 to 10. The depth of root-level objects is 1, and the depth of <code>reports/a.pdf</code> is 2. If omitted, all levels are scanned.</td>
         * </tr>
         * </tbody></table>
         * <p>include and exclude use the same filtering structure. The following three keys are optional strings. Separate multiple values with commas, such as <code>&quot;.pdf,.csv&quot;</code>.</p>
         * <table>
         * <thead>
         * <tr>
         * <th>Key</th>
         * <th>Matching method</th>
         * <th>Example</th>
         * </tr>
         * </thead>
         * <tbody><tr>
         * <td><code>path</code></td>
         * <td>Matches any directory level where the object is located. Use directory names or relative paths without leading or trailing slashes.</td>
         * <td><code>&quot;reports,finance/daily&quot;</code></td>
         * </tr>
         * <tr>
         * <td><code>prefix</code></td>
         * <td>Matches the file name prefix after the directory is removed.</td>
         * <td><code>&quot;invoice-,report-&quot;</code></td>
         * </tr>
         * <tr>
         * <td><code>fileType</code></td>
         * <td>Matches the file name extension. Use extensions with a period to restrict the file type.</td>
         * <td><code>&quot;.pdf,.csv&quot;</code></td>
         * </tr>
         * </tbody></table>
         * <p>For example, to scan PDF and CSV files in the reports directory, exclude the reports/archive directory and its subdirectories, sample 1/100 of the files, and read up to the third level:</p>
         * <pre><code class="language-json">{
         *   &quot;type&quot;: 1,
         *   &quot;bucketList&quot;: [
         *     &quot;example-archive&quot;,
         *     &quot;example-logs&quot;
         *   ],
         *   &quot;include&quot;: {
         *     &quot;path&quot;: &quot;reports&quot;,
         *     &quot;fileType&quot;: &quot;.pdf,.csv&quot;
         *   },
         *   &quot;exclude&quot;: {
         *     &quot;path&quot;: &quot;reports/archive&quot;
         *   },
         *   &quot;sampleRate&quot;: 100,
         *   &quot;depth&quot;: 3
         * }
         * </code></pre>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:0,&quot;bucketList&quot;:[&quot;example-archive&quot;,&quot;example-logs&quot;]}</p>
         */
        public Builder unStructIdentifyRange(String unStructIdentifyRange) {
            this.putQueryParameter("UnStructIdentifyRange", unStructIdentifyRange);
            this.unStructIdentifyRange = unStructIdentifyRange;
            return this;
        }

        @Override
        public SddpBatchCreateTasksRequest build() {
            return new SddpBatchCreateTasksRequest(this);
        } 

    } 

}
