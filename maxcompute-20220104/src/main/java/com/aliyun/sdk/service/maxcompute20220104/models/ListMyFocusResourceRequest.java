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
 * {@link ListMyFocusResourceRequest} extends {@link RequestModel}
 *
 * <p>ListMyFocusResourceRequest</p>
 */
public class ListMyFocusResourceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resTypes")
    private java.util.List<String> resTypes;

    private ListMyFocusResourceRequest(Builder builder) {
        super(builder);
        this.resTypes = builder.resTypes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMyFocusResourceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resTypes
     */
    public java.util.List<String> getResTypes() {
        return this.resTypes;
    }

    public static final class Builder extends Request.Builder<ListMyFocusResourceRequest, Builder> {
        private java.util.List<String> resTypes; 

        private Builder() {
            super();
        } 

        private Builder(ListMyFocusResourceRequest request) {
            super(request);
            this.resTypes = request.resTypes;
        } 

        /**
         * <p>Filters the results by the specified resource types. If this parameter is omitted, all watched resources of the current caller are queried.</p>
         */
        public Builder resTypes(java.util.List<String> resTypes) {
            String resTypesShrink = shrink(resTypes, "resTypes", "json");
            this.putQueryParameter("resTypes", resTypesShrink);
            this.resTypes = resTypes;
            return this;
        }

        @Override
        public ListMyFocusResourceRequest build() {
            return new ListMyFocusResourceRequest(this);
        } 

    } 

}
