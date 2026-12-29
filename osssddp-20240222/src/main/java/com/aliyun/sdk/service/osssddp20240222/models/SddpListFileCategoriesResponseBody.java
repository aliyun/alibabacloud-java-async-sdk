// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpListFileCategoriesResponseBody} extends {@link TeaModel}
 *
 * <p>SddpListFileCategoriesResponseBody</p>
 */
public class SddpListFileCategoriesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FileCategoryList")
    private java.util.List<FileCategoryList> fileCategoryList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpListFileCategoriesResponseBody(Builder builder) {
        this.fileCategoryList = builder.fileCategoryList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpListFileCategoriesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileCategoryList
     */
    public java.util.List<FileCategoryList> getFileCategoryList() {
        return this.fileCategoryList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<FileCategoryList> fileCategoryList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpListFileCategoriesResponseBody model) {
            this.fileCategoryList = model.fileCategoryList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of file categories.</p>
         */
        public Builder fileCategoryList(java.util.List<FileCategoryList> fileCategoryList) {
            this.fileCategoryList = fileCategoryList;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use it to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SddpListFileCategoriesResponseBody build() {
            return new SddpListFileCategoriesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpListFileCategoriesResponseBody} extends {@link TeaModel}
     *
     * <p>SddpListFileCategoriesResponseBody</p>
     */
    public static class FileCategoryList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private Long code;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private FileCategoryList(Builder builder) {
            this.code = builder.code;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileCategoryList create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public Long getCode() {
            return this.code;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long code; 
            private String name; 

            private Builder() {
            } 

            private Builder(FileCategoryList model) {
                this.code = model.code;
                this.name = model.name;
            } 

            /**
             * <p>The file category code. You can obtain it by calling SddpListFileCategories.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder code(Long code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The name of the file category.</p>
             * 
             * <strong>example:</strong>
             * <p>Document</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public FileCategoryList build() {
                return new FileCategoryList(this);
            } 

        } 

    }
}
