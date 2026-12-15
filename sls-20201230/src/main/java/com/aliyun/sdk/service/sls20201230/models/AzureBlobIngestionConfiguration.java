// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link AzureBlobIngestionConfiguration} extends {@link TeaModel}
 *
 * <p>AzureBlobIngestionConfiguration</p>
 */
public class AzureBlobIngestionConfiguration extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("logstore")
    private String logstore;

    @com.aliyun.core.annotation.NameInMap("source")
    private AzureBlobIngestionConfigurationSource source;

    private AzureBlobIngestionConfiguration(Builder builder) {
        this.logstore = builder.logstore;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AzureBlobIngestionConfiguration create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return logstore
     */
    public String getLogstore() {
        return this.logstore;
    }

    /**
     * @return source
     */
    public AzureBlobIngestionConfigurationSource getSource() {
        return this.source;
    }

    public static final class Builder {
        private String logstore; 
        private AzureBlobIngestionConfigurationSource source; 

        private Builder() {
        } 

        private Builder(AzureBlobIngestionConfiguration model) {
            this.logstore = model.logstore;
            this.source = model.source;
        } 

        /**
         * <p>logstore</p>
         * 
         * <strong>example:</strong>
         * <p>myLogstore</p>
         */
        public Builder logstore(String logstore) {
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The datasource config for the Azure Blob import node.</p>
         */
        public Builder source(AzureBlobIngestionConfigurationSource source) {
            this.source = source;
            return this;
        }

        public AzureBlobIngestionConfiguration build() {
            return new AzureBlobIngestionConfiguration(this);
        } 

    } 

}
