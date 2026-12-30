// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link CreateFormationCrawlerRequest} extends {@link RequestModel}
 *
 * <p>CreateFormationCrawlerRequest</p>
 */
public class CreateFormationCrawlerRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CrawlerInfo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String crawlerInfo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private CreateFormationCrawlerRequest(Builder builder) {
        super(builder);
        this.crawlerInfo = builder.crawlerInfo;
        this.DBClusterId = builder.DBClusterId;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateFormationCrawlerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return crawlerInfo
     */
    public String getCrawlerInfo() {
        return this.crawlerInfo;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<CreateFormationCrawlerRequest, Builder> {
        private String crawlerInfo; 
        private String DBClusterId; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(CreateFormationCrawlerRequest request) {
            super(request);
            this.crawlerInfo = request.crawlerInfo;
            this.DBClusterId = request.DBClusterId;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The JSON string that contains the complete configuration information of the crawler. This field is the core parameter. For more information about its internal JSON structure, see the CrawlerInfo structure definition section.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;sourceType&quot;: &quot;OSSWAREHOUSE&quot;,
         *   &quot;dbName&quot;: &quot;your_target_db&quot;,
         *   &quot;sourceInfo&quot;: {
         *     &quot;ossSourceInfo&quot;: {
         *       &quot;sourceMode&quot;: &quot;WAREHOUSE&quot;,
         *       &quot;ossLocations&quot;: [&quot;oss://your-bucket/your-path/&quot;],
         *       &quot;exclusions&quot;: [],
         *       &quot;inclusions&quot;: []
         *     }
         *   },
         *   &quot;classifiers&quot;: [&quot;csv&quot;],
         *   &quot;schemaChangePolicy&quot;: {
         *     &quot;updateRule&quot;: &quot;ONLY_ADD_COLUMN&quot;,
         *     &quot;deleteRule&quot;: &quot;IGNORE&quot;
         *   },
         *   &quot;frequency&quot;: {
         *     &quot;type&quot;: &quot;monthly&quot;,
         *     &quot;cron&quot;: &quot;0+00+00+1+<em>+?+</em>&quot;
         *   },
         *   &quot;configuration&quot;: &quot;adb.crawler.csv.columns.specify.delimiter.char=auto\nadb.crawler.csv.columns.specify.quote.char=auto\n&quot;
         * }</p>
         */
        public Builder crawlerInfo(String crawlerInfo) {
            this.putBodyParameter("CrawlerInfo", crawlerInfo);
            this.crawlerInfo = crawlerInfo;
            return this;
        }

        /**
         * <p>The ID of the AnalyticDB for MySQL instance. This parameter specifies the resource-level scope of the operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>am-bp*****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putBodyParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The region ID of the instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public CreateFormationCrawlerRequest build() {
            return new CreateFormationCrawlerRequest(this);
        } 

    } 

}
