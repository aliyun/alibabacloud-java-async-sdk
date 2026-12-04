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
 * {@link GetAutoMvUtilityTrendRequest} extends {@link RequestModel}
 *
 * <p>GetAutoMvUtilityTrendRequest</p>
 */
public class GetAutoMvUtilityTrendRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("from")
    @com.aliyun.core.annotation.Validation(required = true)
    private String from;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("isAccumulate")
    private Boolean isAccumulate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("to")
    @com.aliyun.core.annotation.Validation(required = true)
    private String to;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private GetAutoMvUtilityTrendRequest(Builder builder) {
        super(builder);
        this.from = builder.from;
        this.isAccumulate = builder.isAccumulate;
        this.to = builder.to;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoMvUtilityTrendRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return from
     */
    public String getFrom() {
        return this.from;
    }

    /**
     * @return isAccumulate
     */
    public Boolean getIsAccumulate() {
        return this.isAccumulate;
    }

    /**
     * @return to
     */
    public String getTo() {
        return this.to;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<GetAutoMvUtilityTrendRequest, Builder> {
        private String from; 
        private Boolean isAccumulate; 
        private String to; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(GetAutoMvUtilityTrendRequest request) {
            super(request);
            this.from = request.from;
            this.isAccumulate = request.isAccumulate;
            this.to = request.to;
            this.type = request.type;
        } 

        /**
         * <p>The start date of the statistical period in yyyyMMdd format. The specified date is included.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20260101</p>
         */
        public Builder from(String from) {
            this.putQueryParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * <p>Specifies whether to display cumulative metrics. Daily values are always returned for costStorage. Default value: false.</p>
         */
        public Builder isAccumulate(Boolean isAccumulate) {
            this.putQueryParameter("isAccumulate", isAccumulate);
            this.isAccumulate = isAccumulate;
            return this;
        }

        /**
         * <p>The end date of the statistical period in yyyyMMdd format. The specified date is included and must not be earlier than from.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20260107</p>
         */
        public Builder to(String to) {
            this.putQueryParameter("to", to);
            this.to = to;
            return this;
        }

        /**
         * <p>The trend metric. Valid values:</p>
         * <ul>
         * <li>count: the number of hits.</li>
         * <li>savedCu: the saved compute units (CUs).</li>
         * <li>savedCalculation: the saved computation volume.</li>
         * <li>savedTime: the saved duration.</li>
         * <li>costStorage: the occupied storage capacity.</li>
         * <li>savedBill: the saved computation costs.
         * Default value: count.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>count</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public GetAutoMvUtilityTrendRequest build() {
            return new GetAutoMvUtilityTrendRequest(this);
        } 

    } 

}
