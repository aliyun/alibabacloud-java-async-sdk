// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DeleteCustomLinesRequest} extends {@link RequestModel}
 *
 * <p>DeleteCustomLinesRequest</p>
 */
public class DeleteCustomLinesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LineIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String lineIds;

    private DeleteCustomLinesRequest(Builder builder) {
        super(builder);
        this.lang = builder.lang;
        this.lineIds = builder.lineIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteCustomLinesRequest create() {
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
     * @return lineIds
     */
    public String getLineIds() {
        return this.lineIds;
    }

    public static final class Builder extends Request.Builder<DeleteCustomLinesRequest, Builder> {
        private String lang; 
        private String lineIds; 

        private Builder() {
            super();
        } 

        private Builder(DeleteCustomLinesRequest request) {
            super(request);
            this.lang = request.lang;
            this.lineIds = request.lineIds;
        } 

        /**
         * <p>The language of the request and response. The default value is <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><p><strong>zh</strong>: Chinese</p>
         * </li>
         * <li><p><strong>en</strong>: English</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The unique IDs of the custom lines. Separate multiple IDs with commas (,). To obtain the unique IDs, call the <a href="https://www.alibabacloud.com/help/en/dns/api-alidns-2015-01-09-describecustomlines?spm=a2c63.p38356.help-menu-search-29697.d_0">DescribeCustomLines</a> operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1*******,2*********</p>
         */
        public Builder lineIds(String lineIds) {
            this.putQueryParameter("LineIds", lineIds);
            this.lineIds = lineIds;
            return this;
        }

        @Override
        public DeleteCustomLinesRequest build() {
            return new DeleteCustomLinesRequest(this);
        } 

    } 

}
