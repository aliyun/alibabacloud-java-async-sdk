// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.airticketopen20230117.models;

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
 * {@link TravelokaIssueCheckRequest} extends {@link RequestModel}
 *
 * <p>TravelokaIssueCheckRequest</p>
 */
public class TravelokaIssueCheckRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("uniqueId")
    private String uniqueId;

    private TravelokaIssueCheckRequest(Builder builder) {
        super(builder);
        this.uniqueId = builder.uniqueId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaIssueCheckRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return uniqueId
     */
    public String getUniqueId() {
        return this.uniqueId;
    }

    public static final class Builder extends Request.Builder<TravelokaIssueCheckRequest, Builder> {
        private String uniqueId; 

        private Builder() {
            super();
        } 

        private Builder(TravelokaIssueCheckRequest request) {
            super(request);
            this.uniqueId = request.uniqueId;
        } 

        /**
         * uniqueId.
         */
        public Builder uniqueId(String uniqueId) {
            this.putBodyParameter("uniqueId", uniqueId);
            this.uniqueId = uniqueId;
            return this;
        }

        @Override
        public TravelokaIssueCheckRequest build() {
            return new TravelokaIssueCheckRequest(this);
        } 

    } 

}
