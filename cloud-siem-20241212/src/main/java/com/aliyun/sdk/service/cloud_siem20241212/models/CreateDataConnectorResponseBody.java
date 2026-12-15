// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link CreateDataConnectorResponseBody} extends {@link TeaModel}
 *
 * <p>CreateDataConnectorResponseBody</p>
 */
public class CreateDataConnectorResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DataConnectorId")
    private String dataConnectorId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateDataConnectorResponseBody(Builder builder) {
        this.dataConnectorId = builder.dataConnectorId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDataConnectorResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataConnectorId
     */
    public String getDataConnectorId() {
        return this.dataConnectorId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String dataConnectorId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateDataConnectorResponseBody model) {
            this.dataConnectorId = model.dataConnectorId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the data connector.</p>
         * 
         * <strong>example:</strong>
         * <p>dc-xxxxx</p>
         */
        public Builder dataConnectorId(String dataConnectorId) {
            this.dataConnectorId = dataConnectorId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>6276D891-*****-55B2-87B9-74D413F7****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateDataConnectorResponseBody build() {
            return new CreateDataConnectorResponseBody(this);
        } 

    } 

}
