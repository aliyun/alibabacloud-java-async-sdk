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
 * {@link DescribeSasAssetStatisticsColumnResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSasAssetStatisticsColumnResponseBody</p>
 */
public class DescribeSasAssetStatisticsColumnResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("StatisticsColumn")
    private String statisticsColumn;

    private DescribeSasAssetStatisticsColumnResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.statisticsColumn = builder.statisticsColumn;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasAssetStatisticsColumnResponseBody create() {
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
     * @return statisticsColumn
     */
    public String getStatisticsColumn() {
        return this.statisticsColumn;
    }

    public static final class Builder {
        private String requestId; 
        private String statisticsColumn; 

        private Builder() {
        } 

        private Builder(DescribeSasAssetStatisticsColumnResponseBody model) {
            this.requestId = model.requestId;
            this.statisticsColumn = model.statisticsColumn;
        } 

        /**
         * <p>Zhu Meng</p>
         * 
         * <strong>example:</strong>
         * <p>FA04081D-25A1-486C-822A-61108E85B3BD</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Queries asset details based on the displayed columns on the Server(s) tab. The detailed information includes the server information, tag, VPC, operating system, and region.</p>
         * 
         * <strong>example:</strong>
         * <p>ServerInfo,tag,vpc,os,region</p>
         */
        public Builder statisticsColumn(String statisticsColumn) {
            this.statisticsColumn = statisticsColumn;
            return this;
        }

        public DescribeSasAssetStatisticsColumnResponseBody build() {
            return new DescribeSasAssetStatisticsColumnResponseBody(this);
        } 

    } 

}
