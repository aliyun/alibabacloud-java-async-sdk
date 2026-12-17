// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link ListFpShotFilesResponseBody} extends {@link TeaModel}
 *
 * <p>ListFpShotFilesResponseBody</p>
 */
public class ListFpShotFilesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FpShotFileList")
    private FpShotFileList fpShotFileList;

    @com.aliyun.core.annotation.NameInMap("NextPageToken")
    private String nextPageToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListFpShotFilesResponseBody(Builder builder) {
        this.fpShotFileList = builder.fpShotFileList;
        this.nextPageToken = builder.nextPageToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFpShotFilesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fpShotFileList
     */
    public FpShotFileList getFpShotFileList() {
        return this.fpShotFileList;
    }

    /**
     * @return nextPageToken
     */
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private FpShotFileList fpShotFileList; 
        private String nextPageToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListFpShotFilesResponseBody model) {
            this.fpShotFileList = model.fpShotFileList;
            this.nextPageToken = model.nextPageToken;
            this.requestId = model.requestId;
        } 

        /**
         * FpShotFileList.
         */
        public Builder fpShotFileList(FpShotFileList fpShotFileList) {
            this.fpShotFileList = fpShotFileList;
            return this;
        }

        /**
         * <p>The token for the next page.</p>
         * 
         * <strong>example:</strong>
         * <p>ae0fd49c0840e14daf0d66a75b83****</p>
         */
        public Builder nextPageToken(String nextPageToken) {
            this.nextPageToken = nextPageToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>25818875-5F78-4A13-BEF6-D7393642CA58</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListFpShotFilesResponseBody build() {
            return new ListFpShotFilesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListFpShotFilesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFpShotFilesResponseBody</p>
     */
    public static class InputFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bucket")
        private String bucket;

        @com.aliyun.core.annotation.NameInMap("Location")
        private String location;

        @com.aliyun.core.annotation.NameInMap("Object")
        private String object;

        private InputFile(Builder builder) {
            this.bucket = builder.bucket;
            this.location = builder.location;
            this.object = builder.object;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputFile create() {
            return builder().build();
        }

        /**
         * @return bucket
         */
        public String getBucket() {
            return this.bucket;
        }

        /**
         * @return location
         */
        public String getLocation() {
            return this.location;
        }

        /**
         * @return object
         */
        public String getObject() {
            return this.object;
        }

        public static final class Builder {
            private String bucket; 
            private String location; 
            private String object; 

            private Builder() {
            } 

            private Builder(InputFile model) {
                this.bucket = model.bucket;
                this.location = model.location;
                this.object = model.object;
            } 

            /**
             * Bucket.
             */
            public Builder bucket(String bucket) {
                this.bucket = bucket;
                return this;
            }

            /**
             * Location.
             */
            public Builder location(String location) {
                this.location = location;
                return this;
            }

            /**
             * Object.
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            public InputFile build() {
                return new InputFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListFpShotFilesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFpShotFilesResponseBody</p>
     */
    public static class FpShotFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileId")
        private String fileId;

        @com.aliyun.core.annotation.NameInMap("InputFile")
        private InputFile inputFile;

        @com.aliyun.core.annotation.NameInMap("PrimaryKey")
        private String primaryKey;

        @com.aliyun.core.annotation.NameInMap("StoreTime")
        private String storeTime;

        private FpShotFile(Builder builder) {
            this.fileId = builder.fileId;
            this.inputFile = builder.inputFile;
            this.primaryKey = builder.primaryKey;
            this.storeTime = builder.storeTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotFile create() {
            return builder().build();
        }

        /**
         * @return fileId
         */
        public String getFileId() {
            return this.fileId;
        }

        /**
         * @return inputFile
         */
        public InputFile getInputFile() {
            return this.inputFile;
        }

        /**
         * @return primaryKey
         */
        public String getPrimaryKey() {
            return this.primaryKey;
        }

        /**
         * @return storeTime
         */
        public String getStoreTime() {
            return this.storeTime;
        }

        public static final class Builder {
            private String fileId; 
            private InputFile inputFile; 
            private String primaryKey; 
            private String storeTime; 

            private Builder() {
            } 

            private Builder(FpShotFile model) {
                this.fileId = model.fileId;
                this.inputFile = model.inputFile;
                this.primaryKey = model.primaryKey;
                this.storeTime = model.storeTime;
            } 

            /**
             * FileId.
             */
            public Builder fileId(String fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * InputFile.
             */
            public Builder inputFile(InputFile inputFile) {
                this.inputFile = inputFile;
                return this;
            }

            /**
             * PrimaryKey.
             */
            public Builder primaryKey(String primaryKey) {
                this.primaryKey = primaryKey;
                return this;
            }

            /**
             * StoreTime.
             */
            public Builder storeTime(String storeTime) {
                this.storeTime = storeTime;
                return this;
            }

            public FpShotFile build() {
                return new FpShotFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListFpShotFilesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFpShotFilesResponseBody</p>
     */
    public static class FpShotFileList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpShotFile")
        private java.util.List<FpShotFile> fpShotFile;

        private FpShotFileList(Builder builder) {
            this.fpShotFile = builder.fpShotFile;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotFileList create() {
            return builder().build();
        }

        /**
         * @return fpShotFile
         */
        public java.util.List<FpShotFile> getFpShotFile() {
            return this.fpShotFile;
        }

        public static final class Builder {
            private java.util.List<FpShotFile> fpShotFile; 

            private Builder() {
            } 

            private Builder(FpShotFileList model) {
                this.fpShotFile = model.fpShotFile;
            } 

            /**
             * FpShotFile.
             */
            public Builder fpShotFile(java.util.List<FpShotFile> fpShotFile) {
                this.fpShotFile = fpShotFile;
                return this;
            }

            public FpShotFileList build() {
                return new FpShotFileList(this);
            } 

        } 

    }
}
