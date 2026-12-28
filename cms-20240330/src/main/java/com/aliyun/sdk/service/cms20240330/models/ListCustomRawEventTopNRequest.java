// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListCustomRawEventTopNRequest} extends {@link RequestModel}
 *
 * <p>ListCustomRawEventTopNRequest</p>
 */
public class ListCustomRawEventTopNRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("reigonId")
    private String reigonId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("enqueueId")
    private String enqueueId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    private ListCustomRawEventTopNRequest(Builder builder) {
        super(builder);
        this.reigonId = builder.reigonId;
        this.enqueueId = builder.enqueueId;
        this.maxResults = builder.maxResults;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCustomRawEventTopNRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return reigonId
     */
    public String getReigonId() {
        return this.reigonId;
    }

    /**
     * @return enqueueId
     */
    public String getEnqueueId() {
        return this.enqueueId;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public static final class Builder extends Request.Builder<ListCustomRawEventTopNRequest, Builder> {
        private String reigonId; 
        private String enqueueId; 
        private Integer maxResults; 

        private Builder() {
            super();
        } 

        private Builder(ListCustomRawEventTopNRequest request) {
            super(request);
            this.reigonId = request.reigonId;
            this.enqueueId = request.enqueueId;
            this.maxResults = request.maxResults;
        } 

        /**
         * reigonId.
         */
        public Builder reigonId(String reigonId) {
            this.putHostParameter("reigonId", reigonId);
            this.reigonId = reigonId;
            return this;
        }

        /**
         * <p>The identifier of the custom event integration. Specify the token of the integration.</p>
         * 
         * <strong>example:</strong>
         * <p>10-00000000000040008000000000000000</p>
         */
        public Builder enqueueId(String enqueueId) {
            this.putPathParameter("enqueueId", enqueueId);
            this.enqueueId = enqueueId;
            return this;
        }

        /**
         * <p>The maximum number of raw events to return. Default value: 10. If the value exceeds 10, it is treated as 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        @Override
        public ListCustomRawEventTopNRequest build() {
            return new ListCustomRawEventTopNRequest(this);
        } 

    } 

}
