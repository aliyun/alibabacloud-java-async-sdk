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
 * {@link GetAttackSurfaceStatisticsRequest} extends {@link RequestModel}
 *
 * <p>GetAttackSurfaceStatisticsRequest</p>
 */
public class GetAttackSurfaceStatisticsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Scene")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> scene;

    private GetAttackSurfaceStatisticsRequest(Builder builder) {
        super(builder);
        this.lang = builder.lang;
        this.scene = builder.scene;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAttackSurfaceStatisticsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return scene
     */
    public java.util.List<String> getScene() {
        return this.scene;
    }

    public static final class Builder extends Request.Builder<GetAttackSurfaceStatisticsRequest, Builder> {
        private String lang; 
        private java.util.List<String> scene; 

        private Builder() {
            super();
        } 

        private Builder(GetAttackSurfaceStatisticsRequest request) {
            super(request);
            this.lang = request.lang;
            this.scene = request.scene;
        } 

        /**
         * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The list of statistical scenarios.</p>
         * <p>This parameter is required.</p>
         */
        public Builder scene(java.util.List<String> scene) {
            this.putQueryParameter("Scene", scene);
            this.scene = scene;
            return this;
        }

        @Override
        public GetAttackSurfaceStatisticsRequest build() {
            return new GetAttackSurfaceStatisticsRequest(this);
        } 

    } 

}
