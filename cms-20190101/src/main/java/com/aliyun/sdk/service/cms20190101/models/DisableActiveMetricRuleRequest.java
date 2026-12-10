// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DisableActiveMetricRuleRequest} extends {@link RequestModel}
 *
 * <p>DisableActiveMetricRuleRequest</p>
 */
public class DisableActiveMetricRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Product")
    @com.aliyun.core.annotation.Validation(required = true)
    private String product;

    private DisableActiveMetricRuleRequest(Builder builder) {
        super(builder);
        this.product = builder.product;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableActiveMetricRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return product
     */
    public String getProduct() {
        return this.product;
    }

    public static final class Builder extends Request.Builder<DisableActiveMetricRuleRequest, Builder> {
        private String product; 

        private Builder() {
            super();
        } 

        private Builder(DisableActiveMetricRuleRequest request) {
            super(request);
            this.product = request.product;
        } 

        /**
         * <p>The name of the Alibaba Cloud service that supports one-click alert rules. Valid values:</p>
         * <ul>
         * <li>ecs: cloud server.</li>
         * <li>rds: ApsaraDB RDS.</li>
         * <li>slb: load balancing.</li>
         * <li>redis_standard: open-source Redis standard architecture.</li>
         * <li>redis_sharding: open-source Redis cluster architecture.</li>
         * <li>redis_splitrw: open-source Redis read/write splitting architecture.</li>
         * <li>mongodb: ApsaraDB for MongoDB (replica set).</li>
         * <li>mongodb_sharding: ApsaraDB for MongoDB (sharded cluster).</li>
         * <li>hbase: ApsaraDB for HBase.</li>
         * <li>elasticsearch: Elasticsearch.</li>
         * <li>opensearch: OpenSearch.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        public Builder product(String product) {
            this.putQueryParameter("Product", product);
            this.product = product;
            return this;
        }

        @Override
        public DisableActiveMetricRuleRequest build() {
            return new DisableActiveMetricRuleRequest(this);
        } 

    } 

}
