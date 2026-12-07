// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetDiagnosisCountRequest} extends {@link RequestModel}
 *
 * <p>GetDiagnosisCountRequest</p>
 */
public class GetDiagnosisCountRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("from")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long from;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("to")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long to;

    private GetDiagnosisCountRequest(Builder builder) {
        super(builder);
        this.from = builder.from;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDiagnosisCountRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return from
     */
    public Long getFrom() {
        return this.from;
    }

    /**
     * @return to
     */
    public Long getTo() {
        return this.to;
    }

    public static final class Builder extends Request.Builder<GetDiagnosisCountRequest, Builder> {
        private Long from; 
        private Long to; 

        private Builder() {
            super();
        } 

        private Builder(GetDiagnosisCountRequest request) {
            super(request);
            this.from = request.from;
            this.to = request.to;
        } 

        /**
         * <p>The start time of the query, specified as a UNIX timestamp in seconds. The value must be greater than 0 and earlier than the value of to.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600</p>
         */
        public Builder from(Long from) {
            this.putQueryParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * <p>The end time of the query, specified as a UNIX timestamp in seconds. The value must be greater than the value of from, and the difference between the two values must not exceed 604,800 seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1735776000</p>
         */
        public Builder to(Long to) {
            this.putQueryParameter("to", to);
            this.to = to;
            return this;
        }

        @Override
        public GetDiagnosisCountRequest build() {
            return new GetDiagnosisCountRequest(this);
        } 

    } 

}
