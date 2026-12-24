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
         * <p>The list of bucket names, separated by commas. The names must be unique, and all buckets must reside in the region specified by BucketRegionId.</p>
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
         * <p>The ID of the OSS region where the buckets reside. Specify this region when you call the operation.</p>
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
         * <p>The number of concurrent scanning tasks. The value must be a positive integer. Default value: 4.</p>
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
         * <p>Specifies whether to scan based on the incremental window. Set this parameter to true if the periodic task only needs to check new or modified objects within the window. Set this parameter to false or omit it if you want to scan the configured scope in each round. The sampling and directory depth configurations in UnStructIdentifyRange still apply.</p>
         */
        public Builder incrementScan(Boolean incrementScan) {
            this.putQueryParameter("IncrementScan", incrementScan);
            this.incrementScan = incrementScan;
            return this;
        }

        /**
         * <p>Specifies whether to start the first scan as soon as possible. Set this parameter to true if you enable the identification feature for the first time and want to obtain results as soon as possible. Set this parameter to false or omit it if you want the scan to start at the beginning of the scheduled period.</p>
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
         * <p>The periodic scheduling configuration. Pass a serialized JSON object string when you call the operation.</p>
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
         * <td>intervalType</td>
         * <td>string</td>
         * <td>Yes</td>
         * <td>The scheduling interval. Valid values: EveryDay, EveryWeek, and EveryMonth.</td>
         * </tr>
         * <tr>
         * <td>runHour</td>
         * <td>integer</td>
         * <td>Yes</td>
         * <td>The hour at which the task is scheduled to run. Valid values: 0 to 23.</td>
         * </tr>
         * <tr>
         * <td>runMinute</td>
         * <td>integer</td>
         * <td>Yes</td>
         * <td>The minute at which the task is scheduled to run. Valid values: 0 to 59.</td>
         * </tr>
         * <tr>
         * <td>intervalDate</td>
         * <td>string</td>
         * <td>Required for weekly or monthly schedules</td>
         * <td>The day within the period. Specify a numeric string, such as &quot;1&quot;. This parameter can be omitted for daily schedules.</td>
         * </tr>
         * </tbody></table>
         * <ul>
         * <li>EveryDay: The task is scheduled at the specified time every day. This is suitable for buckets that are updated frequently. You can omit intervalDate.</li>
         * <li>EveryWeek: The task is scheduled on the selected days of the week. This is suitable for weekly summary objects. Valid values for intervalDate: 1 to 7, which correspond to Monday to Sunday.</li>
         * <li>EveryMonth: The task is scheduled on the selected days of the month. This is suitable for monthly archiving. Valid values for intervalDate: 1 to 28.</li>
         * </ul>
         * <p>For example, schedule the task to run at 02:00 every Monday.</p>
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
         * <p>The scanning scope. Pass a serialized JSON object string when you call the operation. The bucket names and their order in bucketList must exactly match those in BucketList. All buckets share the same scope and sampling configurations.</p>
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
         * <td>type</td>
         * <td>integer</td>
         * <td>Yes</td>
         * <td>The scope type. 0: the entire bucket. This is suitable for unified identification by bucket. 1: specific objects selected by using include and exclude. This is suitable for limiting business directories or excluding archive directories.</td>
         * </tr>
         * <tr>
         * <td>bucketList</td>
         * <td>string[]</td>
         * <td>Yes</td>
         * <td>The list of bucket names to scan.</td>
         * </tr>
         * <tr>
         * <td>include</td>
         * <td>object</td>
         * <td>No</td>
         * <td>Optional when type is set to 1. Retains only objects that meet the configured inclusion conditions. If omitted, no inclusion scope is specified.</td>
         * </tr>
         * <tr>
         * <td>exclude</td>
         * <td>object</td>
         * <td>No</td>
         * <td>Optional when type is set to 1. Excludes objects that match any of the configured exclusion conditions. If omitted, no objects are excluded.</td>
         * </tr>
         * <tr>
         * <td>sampleRate</td>
         * <td>integer</td>
         * <td>No</td>
         * <td>The denominator of the sampling ratio. Valid values: 10, 100, 1000, and 10000, which correspond to sampling ratios of 1/10, 1/100, 1/1000, and 1/10000. If omitted, a full scan is performed.</td>
         * </tr>
         * <tr>
         * <td>depth</td>
         * <td>integer</td>
         * <td>No</td>
         * <td>The maximum scanning depth. Valid values: 1 to 10. The depth of root-level objects is 1, and the depth of reports/a.pdf is 2. If omitted, all levels are scanned.</td>
         * </tr>
         * </tbody></table>
         * <p>include and exclude use the same filtering structure. The following three keys are optional strings. Separate multiple values with commas, such as &quot;.pdf,.csv&quot;.</p>
         * <table>
         * <thead>
         * <tr>
         * <th>Key</th>
         * <th>Matching method</th>
         * <th>Example</th>
         * </tr>
         * </thead>
         * <tbody><tr>
         * <td>path</td>
         * <td>Matches any directory level where the object resides. Use directory names or relative paths without leading or trailing slashes.</td>
         * <td>&quot;reports,finance/daily&quot;</td>
         * </tr>
         * <tr>
         * <td>prefix</td>
         * <td>Matches the file name prefix after the directory is removed.</td>
         * <td>&quot;invoice-,report-&quot;</td>
         * </tr>
         * <tr>
         * <td>fileType</td>
         * <td>Matches the file name suffix. Use suffixes with a period to limit the file extensions.</td>
         * <td>&quot;.pdf,.csv&quot;</td>
         * </tr>
         * </tbody></table>
         * <p>For example, scan PDF and CSV files in the reports directory, exclude the reports/archive directory and its subdirectories, sample 1/100 of the files, and read up to the third level.</p>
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
