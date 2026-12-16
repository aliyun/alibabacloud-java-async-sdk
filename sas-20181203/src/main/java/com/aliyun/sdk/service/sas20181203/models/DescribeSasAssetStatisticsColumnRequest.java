// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeSasAssetStatisticsColumnRequest} extends {@link RequestModel}
 *
 * <p>DescribeSasAssetStatisticsColumnRequest</p>
 */
public class DescribeSasAssetStatisticsColumnRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    private DescribeSasAssetStatisticsColumnRequest(Builder builder) {
        super(builder);
        this.sourceIp = builder.sourceIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasAssetStatisticsColumnRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    public static final class Builder extends Request.Builder<DescribeSasAssetStatisticsColumnRequest, Builder> {
        private String sourceIp; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSasAssetStatisticsColumnRequest request) {
            super(request);
            this.sourceIp = request.sourceIp;
        } 

        /**
         * <pre><code>http(s)://[Endpoint]/?Action=DescribeSasAssetStatisticsColumn
         * &amp;&lt;Common request parameters&gt;
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>1.2.3.4</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        @Override
        public DescribeSasAssetStatisticsColumnRequest build() {
            return new DescribeSasAssetStatisticsColumnRequest(this);
        } 

    } 

}
